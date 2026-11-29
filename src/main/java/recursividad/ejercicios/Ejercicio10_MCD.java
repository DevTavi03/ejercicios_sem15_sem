package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio10_MCD {
    public static Resultado ejecutar(Map<String, String> p) {
        int a = Entrada.entero(p, "a", 48);
        int b = Entrada.entero(p, "b", 18);
        if (a == Integer.MIN_VALUE || b == Integer.MIN_VALUE) throw new IllegalArgumentException("Valor fuera del rango permitido.");
        a = Math.abs(a); b = Math.abs(b);
        StringBuilder t = new StringBuilder();
        int valor = mcd(a, b, t);
        return new Resultado("MCD(" + a + ", " + b + ") = " + valor, t.toString());
    }
    private static int mcd(int a, int b, StringBuilder t) {
        // Caso base: con residuo cero, A es el máximo común divisor.
        if (b == 0) { t.append("mcd(").append(a).append(", 0) = ").append(a); return a; }
        t.append("mcd(").append(a).append(", ").append(b).append(") → mcd(")
                .append(b).append(", ").append(a % b).append(")\n");
        // Caso recursivo: aplicar Euclides a B y al residuo de A entre B.
        return mcd(b, a % b, t);
    }
}
