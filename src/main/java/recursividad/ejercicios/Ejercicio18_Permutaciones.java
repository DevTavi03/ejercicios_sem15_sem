package recursividad.ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Ejercicio18_Permutaciones {
    public static Resultado ejecutar(Map<String, String> p) {
        String texto = Entrada.texto(p, "texto", "sol");
        if (texto.length() > 8) throw new IllegalArgumentException("Usa una palabra de hasta 8 caracteres (máximo 40 320 permutaciones).");
        List<String> resultados = new ArrayList<>();
        permutar(texto.toCharArray(), new boolean[texto.length()], "", resultados);
        StringBuilder t = new StringBuilder();
        listar(resultados, 0, t);
        return new Resultado("Se generaron " + resultados.size() + " permutaciones.", t.toString(), resultados);
    }
    private static void permutar(char[] letras, boolean[] usadas, String actual, List<String> resultados) {
        // Caso base: se usaron todas las letras y se obtuvo una permutación.
        if (actual.length() == letras.length) { resultados.add(actual); return; }
        // Caso recursivo: intentar agregar cada posición que aún no se usa.
        probar(letras, usadas, actual, 0, resultados);
    }
    private static void probar(char[] letras, boolean[] usadas, String actual, int indice, List<String> resultados) {
        // Caso base: ya se probaron todas las posiciones de la palabra.
        if (indice == letras.length) return;
        if (!usadas[indice]) {
            usadas[indice] = true;
            permutar(letras, usadas, actual + letras[indice], resultados);
            usadas[indice] = false;
        }
        // Caso recursivo: evaluar la posición siguiente.
        probar(letras, usadas, actual, indice + 1, resultados);
    }
    private static void listar(List<String> valores, int indice, StringBuilder t) {
        // Caso base: todas las permutaciones están en la traza.
        if (indice == valores.size()) return;
        t.append(valores.get(indice)).append(indice + 1 == valores.size() ? "" : "\n");
        // Caso recursivo: añadir la siguiente permutación.
        listar(valores, indice + 1, t);
    }
}
