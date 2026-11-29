package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio14_SumarArreglo {
    public static Resultado ejecutar(Map<String, String> p) {
        int[] valores = Entrada.arreglo(p);
        StringBuilder t = new StringBuilder();
        long suma = sumar(valores, 0, t);
        return new Resultado("Suma del arreglo = " + suma, t.toString());
    }
    private static long sumar(int[] valores, int indice, StringBuilder t) {
        // Caso base: al llegar al final, la suma restante es cero.
        if (indice == valores.length) { t.append("Suma restante = 0"); return 0; }
        t.append(valores[indice]).append(" + suma desde índice ").append(indice + 1).append("\n");
        // Caso recursivo: sumar el valor actual al resultado del resto.
        return valores[indice] + sumar(valores, indice + 1, t);
    }
}
