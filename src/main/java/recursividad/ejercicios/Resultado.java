package recursividad.ejercicios;

import java.util.LinkedHashMap;
import java.util.Map;

public final class Resultado {
    private final String resultado;
    private final String traza;
    private final Object visualizacion;

    public Resultado(String resultado, String traza) {
        this(resultado, traza, null);
    }

    public Resultado(String resultado, String traza, Object visualizacion) {
        this.resultado = resultado;
        this.traza = traza;
        this.visualizacion = visualizacion;
    }

    public Map<String, Object> comoMapa() {
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("resultado", resultado);
        respuesta.put("traza", traza);
        if (visualizacion != null) respuesta.put("visualizacion", visualizacion);
        return respuesta;
    }
}
