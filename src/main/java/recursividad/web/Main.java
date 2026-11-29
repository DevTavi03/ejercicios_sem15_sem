package recursividad.web;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        WebServer servidor = new WebServer();
        servidor.iniciar();
        System.out.println("Servidor de Recursividad listo en http://localhost:8089");
    }
}
