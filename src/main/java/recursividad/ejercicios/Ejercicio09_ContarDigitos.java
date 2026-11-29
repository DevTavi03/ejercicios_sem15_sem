package recursividad.ejercicios;

import java.util.Map;

public class Ejercicio09_ContarDigitos {
    public static Resultado ejecutar(Map<String, String> p) {
        long n = Entrada.largo(p, "n", 70521);
        StringBuilder t = new StringBuilder();
        int digitos = contar(n, t);
        return new Resultado("El número tiene " + digitos + (digitos == 1 ? " dígito." : " dígitos."), t.toString());
    }
    private static int contar(long n, StringBuilder t) {
        // Caso base: cualquier valor de un dígito (incluido cero) cuenta como uno.
        if (n > -10 && n < 10) { t.append("|").append(n).append("| tiene 1 dígito"); return 1; }
        t.append(n).append(" → ").append(n / 10).append("\n");
        // Caso recursivo: eliminar el último dígito y contar nuevamente.
        return 1 + contar(n / 10, t);
    }
}
