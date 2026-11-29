package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio07_SumaDigitos {
    public static Resultado ejecutar(Map<String, String> p) {
        long n = Entrada.largo(p, "n", 4827);
        if (n < 0) throw new IllegalArgumentException("Ingresa un entero no negativo.");
        StringBuilder t = new StringBuilder();
        long suma = sumar(n, t);
        return new Resultado("Suma de dígitos de " + n + " = " + suma, t.toString());
    }
    private static long sumar(long n, StringBuilder t) {
        // Caso base: un solo dígito aporta su propio valor.
        if (n < 10) { t.append(n).append(" → ").append(n); return n; }
        t.append(n % 10).append(" + ");
        // Caso recursivo: sumar el último dígito con la suma del resto.
        return n % 10 + sumar(n / 10, t);
    }
}
