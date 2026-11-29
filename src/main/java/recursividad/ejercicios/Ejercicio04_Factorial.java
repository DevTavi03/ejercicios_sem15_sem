package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio04_Factorial {
    public static Resultado ejecutar(Map<String, String> p) {
        int n = Entrada.entero(p, "n", 6);
        if (n < 0 || n > 20) throw new IllegalArgumentException("N debe estar entre 0 y 20.");
        StringBuilder t = new StringBuilder();
        long valor = factorial(n, t);
        return new Resultado(n + "! = " + valor, t.toString());
    }
    private static long factorial(int n, StringBuilder t) {
        // Caso base: 0! = 1.
        if (n <= 1) { t.append(n).append("! = 1 (caso base)"); return 1; }
        t.append(n).append("! = ").append(n).append(" × ").append(n - 1).append("!\n");
        // Caso recursivo: N multiplicado por el factorial de N-1.
        return n * factorial(n - 1, t);
    }
}
