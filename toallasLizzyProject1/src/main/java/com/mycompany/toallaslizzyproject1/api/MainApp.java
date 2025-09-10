package com.mycompany.toallaslizzyproject1.api;

import java.io.IOException;
import java.net.URI;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

public class MainApp {

    public static final String BASE_URI = "http://localhost:8084/api/";

    public static HttpServer startServer() {
        final ResourceConfig rc = new ResourceConfig().packages("com.mycompany.toallaslizzyproject1.api");
        return GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
    }

    public static void main(String[] args) throws IOException {
        final HttpServer server = startServer();
        System.out.println("🚀 Servidor iniciado en: " + BASE_URI);
        System.out.println("Presiona CTRL+C para detener...");

        // Mantiene vivo el servidor sin que la consola se cierre
        try {
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            server.shutdownNow();
        }
    }
}
