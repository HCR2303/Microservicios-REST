package com.ebac.microservicios;


import com.ebac.microservicios.dataBase.ServicioApp;
import com.ebac.microservicios.renderizado.RenderApp;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class StartApp {

    public static void main(String[] args) {
        // Paso 1: Construcción del contexto para la Base de Datos.
        // Se llama a la clase secundaria ConfiguracionDataBase.
        new SpringApplicationBuilder(ServicioApp.class)
                // Paso 2: Se asigna el puerto principal (ej. 8080) y un nombre al servicio.
                .properties("server.port=8081", "spring.application.name=servicio-database")
                // Paso 3: Se ejecuta el hilo correspondiente a la base de datos.
                .run(args);

        // Paso 4: Construcción del contexto para el Renderizado.
        // Se llama a la clase secundaria ConfiguracionRenderizado.
        new SpringApplicationBuilder(RenderApp.class)
                // Paso 5: Se asigna un puerto diferente (ej. 8081) para evitar conflictos de red.
                .properties("server.port=8082", "spring.application.name=servicio-renderizado")
                // Paso 6: Se ejecuta el hilo correspondiente al renderizado de la interfaz.
                .run(args);
    }
}
