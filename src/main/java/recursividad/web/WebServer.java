package recursividad.web;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import recursividad.ejercicios.*;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executors;

public class WebServer {
    private static final int PUERTO = 8089;
    private final HttpServer servidor;

    public WebServer() throws IOException {
        servidor = HttpServer.create(new InetSocketAddress("localhost", PUERTO), 0);
        servidor.createContext("/", this::atender);
        servidor.setExecutor(Executors.newCachedThreadPool());
    }

    public void iniciar() {
        servidor.start();
    }

    private void atender(HttpExchange exchange) throws IOException {
        try {
            String ruta = exchange.getRequestURI().getPath();
            if ("/".equals(ruta) && "GET".equals(exchange.getRequestMethod())) {
                servirInicio(exchange);
            } else if (ruta.startsWith("/api/ejercicio/")) {
                servirEjercicio(exchange, ruta.substring("/api/ejercicio/".length()));
            } else {
                responder(exchange, 404, Map.of("error", "Ruta no encontrada."));
            }
        } catch (IllegalArgumentException e) {
            responder(exchange, 400, Map.of("error", e.getMessage()));
        } catch (ArithmeticException e) {
            responder(exchange, 400, Map.of("error", "El resultado excede el rango numérico permitido."));
        } finally {
            exchange.close();
        }
    }

    private void servirInicio(HttpExchange exchange) throws IOException {
        byte[] html;
        try (InputStream recurso = WebServer.class.getResourceAsStream("/index.html")) {
            if (recurso != null) {
                html = recurso.readAllBytes();
            } else {
                Path archivo = Path.of("src", "main", "resources", "index.html");
                if (!Files.isRegularFile(archivo)) throw new IOException("No se encontró src/main/resources/index.html.");
                html = Files.readAllBytes(archivo);
            }
        }
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        exchange.sendResponseHeaders(200, html.length);
        exchange.getResponseBody().write(html);
    }

    private void servirEjercicio(HttpExchange exchange, String numeroTexto) throws IOException {
        if (!"POST".equals(exchange.getRequestMethod()) && !"GET".equals(exchange.getRequestMethod())) {
            responder(exchange, 405, Map.of("error", "Usa GET o POST."));
            return;
        }
        int numero;
        try {
            numero = Integer.parseInt(numeroTexto);
        } catch (NumberFormatException e) {
            responder(exchange, 404, Map.of("error", "Número de ejercicio inválido."));
            return;
        }
        Map<String, String> parametros = parametros(exchange);
        ResultadoEjercicio resultado = ejecutar(numero, parametros);
        responder(exchange, 200, resultado.datos);
    }

    private record ResultadoEjercicio(Map<String, Object> datos) { }

    private ResultadoEjercicio ejecutar(int numero, Map<String, String> p) {
        Object resultado = switch (numero) {
            case 1 -> Ejercicio01_ContarAscendente.ejecutar(p);
            case 2 -> Ejercicio02_ContarDescendente.ejecutar(p);
            case 3 -> Ejercicio03_SumarNaturales.ejecutar(p);
            case 4 -> Ejercicio04_Factorial.ejecutar(p);
            case 5 -> Ejercicio05_Potencia.ejecutar(p);
            case 6 -> Ejercicio06_Fibonacci.ejecutar(p);
            case 7 -> Ejercicio07_SumaDigitos.ejecutar(p);
            case 8 -> Ejercicio08_InvertirNumero.ejecutar(p);
            case 9 -> Ejercicio09_ContarDigitos.ejecutar(p);
            case 10 -> Ejercicio10_MCD.ejecutar(p);
            case 11 -> Ejercicio11_InvertirCadena.ejecutar(p);
            case 12 -> Ejercicio12_Palindromo.ejecutar(p);
            case 13 -> Ejercicio13_BuscarElemento.ejecutar(p);
            case 14 -> Ejercicio14_SumarArreglo.ejecutar(p);
            case 15 -> Ejercicio15_EncontrarMaximo.ejecutar(p);
            case 16 -> Ejercicio16_TorresDeHanoi.ejecutar(p);
            case 17 -> Ejercicio17_BusquedaBinaria.ejecutar(p);
            case 18 -> Ejercicio18_Permutaciones.ejecutar(p);
            case 19 -> Ejercicio19_Laberinto.ejecutar(p);
            case 20 -> Ejercicio20_RecorridoArbolBinario.ejecutar(p);
            default -> throw new IllegalArgumentException("El ejercicio debe estar entre 1 y 20.");
        };
        return new ResultadoEjercicio(((recursividad.ejercicios.Resultado) resultado).comoMapa());
    }

    private Map<String, String> parametros(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getRawQuery();
        String body = "";
        if ("POST".equals(exchange.getRequestMethod())) {
            byte[] datos = exchange.getRequestBody().readNBytes(65_537);
            if (datos.length > 65_536) throw new IllegalArgumentException("El formulario es demasiado grande.");
            body = new String(datos, StandardCharsets.UTF_8);
        }
        Map<String, String> valores = new LinkedHashMap<>();
        decodificar(query, valores);
        decodificar(body, valores);
        return valores;
    }

    private void decodificar(String datos, Map<String, String> destino) {
        if (datos == null || datos.isBlank()) return;
        for (String par : datos.split("&")) {
            int separador = par.indexOf('=');
            String clave = separador < 0 ? par : par.substring(0, separador);
            String valor = separador < 0 ? "" : par.substring(separador + 1);
            destino.put(URLDecoder.decode(clave, StandardCharsets.UTF_8),
                    URLDecoder.decode(valor, StandardCharsets.UTF_8));
        }
    }

    private void responder(HttpExchange exchange, int estado, Object contenido) throws IOException {
        byte[] cuerpo = Json.serializar(contenido).getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        exchange.sendResponseHeaders(estado, cuerpo.length);
        exchange.getResponseBody().write(cuerpo);
    }
}
