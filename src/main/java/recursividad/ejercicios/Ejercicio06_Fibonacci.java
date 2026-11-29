package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio06_Fibonacci {
    public static Resultado ejecutar(Map<String, String> p) {
        int n = Entrada.entero(p, "n", 10);
        if (n < 0 || n > 92) throw new IllegalArgumentException("N debe estar entre 0 y 92.");
        StringBuilder t = new StringBuilder();
        long valor = fibonacci(n, 0, 1, t);
        return new Resultado("F(" + n + ") = " + valor, t.toString());
    }
    private static long fibonacci(int n, long actual, long siguiente, StringBuilder t) {
        // Caso base: actual es el término de Fibonacci solicitado.
        if (n == 0) { t.append("F(0) = ").append(actual); return actual; }
        t.append("F(").append(n).append("): avanzar (").append(actual).append(", ")
                .append(siguiente).append(")\n");
        // Caso recursivo: avanzar conservando los dos términos consecutivos.
        return fibonacci(n - 1, siguiente, Math.addExact(actual, siguiente), t);
    }
}
