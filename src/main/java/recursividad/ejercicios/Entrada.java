package recursividad.ejercicios;

import java.util.Map;

final class Entrada {
    private Entrada() { }

    static int entero(Map<String, String> datos, String campo, int predeterminado) {
        String valor = datos.get(campo);
        if (valor == null || valor.isBlank()) return predeterminado;
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + campo + "' debe ser un número entero.");
        }
    }

    static long largo(Map<String, String> datos, String campo, long predeterminado) {
        String valor = datos.get(campo);
        if (valor == null || valor.isBlank()) return predeterminado;
        try {
            return Long.parseLong(valor.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + campo + "' debe ser un entero válido.");
        }
    }

    static String texto(Map<String, String> datos, String campo, String predeterminado) {
        String valor = datos.get(campo);
        return valor == null ? predeterminado : valor;
    }

    static int[] arreglo(Map<String, String> datos) {
        return arreglo(datos, "4, 8, 2, 9, 5");
    }

    static int[] arreglo(Map<String, String> datos, String predeterminado) {
        String valor = texto(datos, "arreglo", predeterminado).trim();
        if (valor.isEmpty()) valor = predeterminado;
        if (valor.isEmpty()) throw new IllegalArgumentException("Ingresa al menos un número.");
        String[] partes = valor.split(",");
        if (partes.length > 200) throw new IllegalArgumentException("El arreglo admite hasta 200 elementos.");
        return convertir(partes, 0, new int[partes.length]);
    }

    private static int[] convertir(String[] partes, int indice, int[] valores) {
        // Caso base: todos los valores separados por comas fueron convertidos.
        if (indice == partes.length) return valores;
        try {
            valores[indice] = Integer.parseInt(partes[indice].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El arreglo debe contener solo enteros separados por comas.");
        }
        // Caso recursivo: convertir el siguiente elemento.
        return convertir(partes, indice + 1, valores);
    }

    static String limitar(StringBuilder traza) {
        return traza.toString();
    }
}
