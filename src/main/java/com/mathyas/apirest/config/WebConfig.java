package com.mathyas.apirest.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

//esta clase es para configurar el acceso a los archivos subidos
//de esta manera podemos acceder a los archivos subidos desde el navegador
//por ejemplo si subimos una imagen y la guardamos en la carpeta uploads
@Configuration //indica que es una clase de configuracion que se carga al iniciar la aplicacion
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String uploadPath = Paths.get("uploads").toAbsolutePath().toUri().toString();
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
    }
}

