package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio05_Potencia {
    public static Resultado ejecutar(Map<String, String> p) {
        long base = Entrada.largo(p, "base", 2);
        int exponente = Entrada.entero(p, "exponente", 8);
        if (exponente < 0 || exponente > 63) throw new IllegalArgumentException("El exponente debe estar entre 0 y 63.");
        StringBuilder t = new StringBuilder();
        long valor = potencia(base, exponente, t);
        return new Resultado(base + "^" + exponente + " = " + valor, t.toString());
    }
    private static long potencia(long base, int exponente, StringBuilder t) {
        // Caso base: toda base elevada a cero vale uno.
        if (exponente == 0) { t.append(base).append("^0 = 1 (caso base)"); return 1; }
        t.append(base).append("^").append(exponente).append(" = ").append(base)
                .append(" × ").append(base).append("^").append(exponente - 1).append("\n");
        // Caso recursivo: multiplicar la base por la potencia de exponente menor.
        return Math.multiplyExact(base, potencia(base, exponente - 1, t));
    }
}
