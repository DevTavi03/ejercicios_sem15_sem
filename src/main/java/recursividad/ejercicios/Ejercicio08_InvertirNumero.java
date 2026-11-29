package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio08_InvertirNumero {
    public static Resultado ejecutar(Map<String, String> p) {
        long n = Entrada.largo(p, "n", 12340);
        if (n < 0) throw new IllegalArgumentException("Ingresa un entero no negativo.");
        StringBuilder t = new StringBuilder();
        long invertido = invertir(n, 0, t);
        return new Resultado("Número invertido: " + invertido, t.toString());
    }
    private static long invertir(long n, long acumulado, StringBuilder t) {
        // Caso base: ya no quedan dígitos por añadir.
        if (n == 0) { t.append("Resultado acumulado: ").append(acumulado); return acumulado; }
        long nuevo = Math.addExact(Math.multiplyExact(acumulado, 10), n % 10);
        t.append(n).append(" → ").append(nuevo).append("\n");
        // Caso recursivo: añadir el último dígito al acumulado y reducir N.
        return invertir(n / 10, nuevo, t);
    }
}
