package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio01_ContarAscendente {
    public static Resultado ejecutar(Map<String, String> p) {
        int n = Entrada.entero(p, "n", 7);
        validar(n, 500);
        StringBuilder traza = new StringBuilder();
        contar(1, n, traza);
        return new Resultado(n < 1 ? "No hay números en el rango." : "Conteo completado hasta " + n + ".", traza.toString());
    }
    private static void validar(int n, int max) {
        if (n > max) throw new IllegalArgumentException("N debe ser menor o igual a " + max + ".");
    }
    private static void contar(int actual, int n, StringBuilder t) {
        // Caso base: el contador supera N.
        if (actual > n) return;
        t.append(actual).append(actual == n ? "" : " → ");
        // Caso recursivo: continuar con el siguiente entero.
        contar(actual + 1, n, t);
    }
}
