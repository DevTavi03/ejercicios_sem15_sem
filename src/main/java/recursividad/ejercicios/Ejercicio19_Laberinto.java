package recursividad.ejercicios;

import java.util.LinkedHashMap;
import java.util.Map;

public class Ejercicio19_Laberinto {
    private static final int[][] LABERINTO = {
            {0, 0, 1, 0, 0},
            {1, 0, 1, 0, 1},
            {0, 0, 0, 0, 0},
            {0, 1, 1, 1, 0},
            {0, 0, 0, 1, 0}
    };

    public static Resultado ejecutar(Map<String, String> p) {
        boolean[][] visitado = new boolean[LABERINTO.length][LABERINTO[0].length];
        boolean[][] camino = new boolean[LABERINTO.length][LABERINTO[0].length];
        StringBuilder t = new StringBuilder();
        boolean encontrado = resolver(0, 0, visitado, camino, t);
        Map<String, Object> visualizacion = new LinkedHashMap<>();
        visualizacion.put("laberinto", LABERINTO);
        visualizacion.put("camino", camino);
        return new Resultado(encontrado ? "Ruta encontrada desde S hasta E." : "No existe una ruta.",
                t.toString(), visualizacion);
    }

    private static boolean resolver(int fila, int columna, boolean[][] visitado, boolean[][] camino,
                                    StringBuilder t) {
        // Caso base: rechazar posiciones fuera del tablero, paredes o celdas visitadas.
        if (fila < 0 || columna < 0 || fila >= LABERINTO.length || columna >= LABERINTO[0].length
                || LABERINTO[fila][columna] == 1 || visitado[fila][columna]) return false;
        visitado[fila][columna] = true;
        camino[fila][columna] = true;
        t.append("Visitar (").append(fila).append(", ").append(columna).append(")\n");
        // Caso base: la esquina inferior derecha es la salida.
        if (fila == LABERINTO.length - 1 && columna == LABERINTO[0].length - 1) {
            t.append("Salida encontrada.");
            return true;
        }
        // Caso recursivo: explorar vecinos hasta alcanzar la salida.
        if (resolver(fila + 1, columna, visitado, camino, t)
                || resolver(fila, columna + 1, visitado, camino, t)
                || resolver(fila - 1, columna, visitado, camino, t)
                || resolver(fila, columna - 1, visitado, camino, t)) return true;
        camino[fila][columna] = false;
        t.append("Retroceder desde (").append(fila).append(", ").append(columna).append(")\n");
        return false;
    }
}
