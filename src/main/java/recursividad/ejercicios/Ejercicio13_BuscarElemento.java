package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio13_BuscarElemento {
    public static Resultado ejecutar(Map<String, String> p) {
        int[] valores = Entrada.arreglo(p);
        int objetivo = Entrada.entero(p, "objetivo", 9);
        StringBuilder t = new StringBuilder();
        int indice = buscar(valores, objetivo, 0, t);
        return new Resultado(indice < 0 ? objetivo + " no se encontró." : objetivo + " está en el índice " + indice + ".",
                t.toString());
    }
    private static int buscar(int[] valores, int objetivo, int indice, StringBuilder t) {
        // Caso base: se recorrieron todos los elementos sin encontrar el valor.
        if (indice == valores.length) { t.append("Fin del arreglo: elemento ausente."); return -1; }
        t.append("Índice ").append(indice).append(": ").append(valores[indice]).append("\n");
        if (valores[indice] == objetivo) { t.append("Coincidencia encontrada."); return indice; }
        // Caso recursivo: buscar en la siguiente posición.
        return buscar(valores, objetivo, indice + 1, t);
    }
}
