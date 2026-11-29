package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio11_InvertirCadena {
    public static Resultado ejecutar(Map<String, String> p) {
        String texto = Entrada.texto(p, "texto", "recursividad");
        if (texto.length() > 500) throw new IllegalArgumentException("La cadena admite hasta 500 caracteres.");
        StringBuilder t = new StringBuilder();
        String invertida = invertir(texto, t);
        return new Resultado("Cadena invertida: " + invertida, t.toString());
    }
    private static String invertir(String texto, StringBuilder t) {
        // Caso base: una cadena vacía o de un carácter ya está invertida.
        if (texto.length() <= 1) { t.append("Base: \"").append(texto).append("\""); return texto; }
        t.append("invertir(\"").append(texto).append("\") → mover '")
                .append(texto.charAt(0)).append("' al final\n");
        // Caso recursivo: invertir el resto y agregar el primer carácter al final.
        return invertir(texto.substring(1), t) + texto.charAt(0);
    }
}
