package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio17_BusquedaBinaria {
    public static Resultado ejecutar(Map<String, String> p) {
        int[] valores = Entrada.arreglo(p, "1, 3, 5, 7, 9, 11");
        validarOrden(valores, 1);
        int objetivo = Entrada.entero(p, "objetivo", 7);
        StringBuilder t = new StringBuilder();
        int indice = buscar(valores, objetivo, 0, valores.length - 1, t);
        return new Resultado(indice < 0 ? objetivo + " no se encontró." : objetivo + " está en el índice " + indice + ".",
                t.toString());
    }
    private static void validarOrden(int[] valores, int indice) {
        // Caso base: los pares adyacentes quedaron verificados.
        if (indice >= valores.length) return;
        if (valores[indice] < valores[indice - 1]) {
            throw new IllegalArgumentException("El arreglo debe estar ordenado de menor a mayor.");
        }
        // Caso recursivo: verificar el siguiente par adyacente.
        validarOrden(valores, indice + 1);
    }
    private static int buscar(int[] valores, int objetivo, int izquierda, int derecha, StringBuilder t) {
        // Caso base: el intervalo quedó vacío.
        if (izquierda > derecha) { t.append("Intervalo vacío: elemento ausente."); return -1; }
        int medio = izquierda + (derecha - izquierda) / 2;
        t.append("Intervalo [").append(izquierda).append(", ").append(derecha)
                .append("], centro ").append(medio).append(" = ").append(valores[medio]).append("\n");
        if (valores[medio] == objetivo) { t.append("Coincidencia encontrada."); return medio; }
        // Caso recursivo: reducir el intervalo a la mitad posible.
        return objetivo < valores[medio]
                ? buscar(valores, objetivo, izquierda, medio - 1, t)
                : buscar(valores, objetivo, medio + 1, derecha, t);
    }
}
