package recursividad.ejercicios;

import java.util.LinkedHashMap;
import java.util.Map;

public class Ejercicio20_RecorridoArbolBinario {
    public static class Nodo {
        public final int valor;
        public Nodo izquierdo;
        public Nodo derecho;

        public Nodo(int valor) { this.valor = valor; }
    }

    public static Resultado ejecutar(Map<String, String> p) {
        Nodo raiz = new Nodo(1);
        raiz.izquierdo = new Nodo(2);
        raiz.derecho = new Nodo(3);
        raiz.izquierdo.izquierdo = new Nodo(4);
        raiz.izquierdo.derecho = new Nodo(5);
        raiz.derecho.izquierdo = new Nodo(6);
        raiz.derecho.derecho = new Nodo(7);
        StringBuilder pre = new StringBuilder();
        StringBuilder in = new StringBuilder();
        StringBuilder post = new StringBuilder();
        preorden(raiz, pre);
        inorden(raiz, in);
        postorden(raiz, post);
        Map<String, Object> visualizacion = new LinkedHashMap<>();
        visualizacion.put("preorden", pre.toString().trim());
        visualizacion.put("inorden", in.toString().trim());
        visualizacion.put("postorden", post.toString().trim());
        return new Resultado("Árbol binario de ejemplo con raíz 1 y siete nodos.",
                "Preorden: raíz → izquierda → derecha\nInorden: izquierda → raíz → derecha\n"
                        + "Postorden: izquierda → derecha → raíz", visualizacion);
    }

    private static void preorden(Nodo nodo, StringBuilder salida) {
        // Caso base: un nodo nulo representa un subárbol vacío.
        if (nodo == null) return;
        salida.append(nodo.valor).append(" ");
        // Caso recursivo: visitar raíz, subárbol izquierdo y subárbol derecho.
        preorden(nodo.izquierdo, salida);
        preorden(nodo.derecho, salida);
    }

    private static void inorden(Nodo nodo, StringBuilder salida) {
        // Caso base: un nodo nulo representa un subárbol vacío.
        if (nodo == null) return;
        // Caso recursivo: visitar subárbol izquierdo, raíz y subárbol derecho.
        inorden(nodo.izquierdo, salida);
        salida.append(nodo.valor).append(" ");
        inorden(nodo.derecho, salida);
    }

    private static void postorden(Nodo nodo, StringBuilder salida) {
        // Caso base: un nodo nulo representa un subárbol vacío.
        if (nodo == null) return;
        // Caso recursivo: visitar subárbol izquierdo, subárbol derecho y raíz.
        postorden(nodo.izquierdo, salida);
        postorden(nodo.derecho, salida);
        salida.append(nodo.valor).append(" ");
    }
}
