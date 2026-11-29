package recursividad.web;

import java.lang.reflect.Array;
import java.util.List;
import java.util.Map;

final class Json {
    private Json() { }

    static String serializar(Object valor) {
        StringBuilder salida = new StringBuilder();
        escribir(valor, salida);
        return salida.toString();
    }

    private static void escribir(Object valor, StringBuilder salida) {
        if (valor == null) {
            salida.append("null");
        } else if (valor instanceof String texto) {
            cadena(texto, salida);
        } else if (valor instanceof Number || valor instanceof Boolean) {
            salida.append(valor);
        } else if (valor instanceof Map<?, ?> mapa) {
            salida.append('{');
            boolean primero = true;
            for (Map.Entry<?, ?> entrada : mapa.entrySet()) {
                if (!primero) salida.append(',');
                cadena(String.valueOf(entrada.getKey()), salida);
                salida.append(':');
                escribir(entrada.getValue(), salida);
                primero = false;
            }
            salida.append('}');
        } else if (valor instanceof List<?> lista) {
            salida.append('[');
            escribirLista(lista, 0, salida);
            salida.append(']');
        } else if (valor.getClass().isArray()) {
            salida.append('[');
            escribirArreglo(valor, 0, salida);
            salida.append(']');
        } else {
            cadena(String.valueOf(valor), salida);
        }
    }

    private static void escribirLista(List<?> lista, int indice, StringBuilder salida) {
        // Caso base: todos los elementos de la lista fueron serializados.
        if (indice == lista.size()) return;
        if (indice > 0) salida.append(',');
        escribir(lista.get(indice), salida);
        // Caso recursivo: serializar el siguiente elemento.
        escribirLista(lista, indice + 1, salida);
    }

    private static void escribirArreglo(Object arreglo, int indice, StringBuilder salida) {
        // Caso base: todos los elementos del arreglo fueron serializados.
        if (indice == Array.getLength(arreglo)) return;
        if (indice > 0) salida.append(',');
        escribir(Array.get(arreglo, indice), salida);
        // Caso recursivo: serializar el siguiente elemento.
        escribirArreglo(arreglo, indice + 1, salida);
    }

    private static void cadena(String texto, StringBuilder salida) {
        salida.append('"');
        texto.codePoints().forEach(cp -> {
            switch (cp) {
                case '"' -> salida.append("\\\"");
                case '\\' -> salida.append("\\\\");
                case '\b' -> salida.append("\\b");
                case '\f' -> salida.append("\\f");
                case '\n' -> salida.append("\\n");
                case '\r' -> salida.append("\\r");
                case '\t' -> salida.append("\\t");
                default -> {
                    if (cp < 0x20) salida.append(String.format("\\u%04x", cp));
                    else salida.appendCodePoint(cp);
                }
            }
        });
        salida.append('"');
    }
}
