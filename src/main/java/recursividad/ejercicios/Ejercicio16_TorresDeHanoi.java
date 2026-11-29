package recursividad.ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Ejercicio16_TorresDeHanoi {
    public static Resultado ejecutar(Map<String, String> p) {
        int n = Entrada.entero(p, "n", 3);
        if (n < 1 || n > 10) throw new IllegalArgumentException("Elige entre 1 y 10 discos para mantener la visualización legible.");
        List<String> movimientos = new ArrayList<>();
        resolver(n, "A", "C", "B", movimientos);
        StringBuilder t = new StringBuilder();
        enumerar(movimientos, 0, t);
        return new Resultado(movimientos.size() + " movimientos para trasladar " + n + " discos.",
                t.toString(), movimientos);
    }
    private static void resolver(int n, String origen, String destino, String auxiliar, List<String> pasos) {
        // Caso base: trasladar directamente el disco único.
        if (n == 1) { pasos.add(origen + " → " + destino); return; }
        // Caso recursivo: mover N-1, trasladar el disco mayor y mover N-1.
        resolver(n - 1, origen, auxiliar, destino, pasos);
        pasos.add(origen + " → " + destino);
        resolver(n - 1, auxiliar, destino, origen, pasos);
    }
    private static void enumerar(List<String> pasos, int indice, StringBuilder t) {
        // Caso base: todos los movimientos ya se incorporaron a la traza.
        if (indice == pasos.size()) return;
        t.append(indice + 1).append(". ").append(pasos.get(indice)).append("\n");
        // Caso recursivo: incorporar el siguiente movimiento.
        enumerar(pasos, indice + 1, t);
    }
}
