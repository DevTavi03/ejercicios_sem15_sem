package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio03_SumarNaturales {
    public static Resultado ejecutar(Map<String, String> p) {
        int n = Entrada.entero(p, "n", 8);
        if (n < 0 || n > 500) throw new IllegalArgumentException("N debe estar entre 0 y 500.");
        StringBuilder t = new StringBuilder();
        long suma = sumar(n, t);
        return new Resultado("1 + … + " + n + " = " + suma, t.toString());
    }
    private static long sumar(int n, StringBuilder t) {
        // Caso base: sumar hasta cero da cero.
        if (n == 0) { t.append("S(0) = 0"); return 0; }
        t.append("S(").append(n).append(") = ").append(n).append(" + S(").append(n - 1).append(")\n");
        // Caso recursivo: N más la suma de los naturales anteriores.
        return n + sumar(n - 1, t);
    }
}
