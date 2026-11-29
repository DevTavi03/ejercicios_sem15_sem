package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio12_Palindromo {
    public static Resultado ejecutar(Map<String, String> p) {
        String palabra = Entrada.texto(p, "texto", "reconocer").toLowerCase();
        if (palabra.length() > 500) throw new IllegalArgumentException("La palabra admite hasta 500 caracteres.");
        StringBuilder t = new StringBuilder();
        boolean palindromo = comprobar(palabra, 0, palabra.length() - 1, t);
        return new Resultado(palindromo ? "Sí, es un palíndromo." : "No es un palíndromo.", t.toString());
    }
    private static boolean comprobar(String texto, int izquierda, int derecha, StringBuilder t) {
        // Caso base: los índices se encuentran o cruzan; todos los pares coincidieron.
        if (izquierda >= derecha) {
            t.append("Los índices se cruzaron: la palabra es palíndroma.");
            return true;
        }
        t.append(texto.charAt(izquierda)).append(" = ").append(texto.charAt(derecha)).append("?\n");
        if (texto.charAt(izquierda) != texto.charAt(derecha)) {
            t.append("Las letras son distintas: no es palíndromo.");
            return false;
        }
        // Caso recursivo: comparar los caracteres hacia el centro.
        return comprobar(texto, izquierda + 1, derecha - 1, t);
    }
}
