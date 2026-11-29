package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio15_EncontrarMaximo {
    public static Resultado ejecutar(Map<String, String> p) {
        int[] valores = Entrada.arreglo(p);
        StringBuilder t = new StringBuilder();
        int maximo = maximo(valores, valores.length - 1, t);
        return new Resultado("Máximo del arreglo = " + maximo, t.toString());
    }
    private static int maximo(int[] valores, int indice, StringBuilder t) {
        // Caso base: un elemento por sí solo es el máximo de su segmento.
        if (indice == 0) { t.append("Base: máximo parcial = ").append(valores[0]); return valores[0]; }
        int parcial = maximo(valores, indice - 1, t);
        int elegido = valores[indice] > parcial ? valores[indice] : parcial;
        t.append("\nComparar ").append(valores[indice]).append(" con ").append(parcial)
                .append(" → ").append(elegido);
        // Caso recursivo: comparar el elemento final con el máximo del segmento anterior.
        return elegido;
    }
}
