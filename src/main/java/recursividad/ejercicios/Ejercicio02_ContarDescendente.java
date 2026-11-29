package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio02_ContarDescendente {
    public static Resultado ejecutar(Map<String, String> p) {
        int n = Entrada.entero(p, "n", 7);
        if (n > 500) throw new IllegalArgumentException("N debe ser menor o igual a 500.");
        StringBuilder t = new StringBuilder();
        contar(n, t);
        return new Resultado("Conteo descendente desde " + n + ".", t.toString());
    }
    private static void contar(int n, StringBuilder t) {
        // Caso base: se llegó por debajo de uno.
        if (n < 1) return;
        t.append(n).append(n == 1 ? "" : " → ");
        // Caso recursivo: continuar con el entero anterior.
        contar(n - 1, t);
    }
}
