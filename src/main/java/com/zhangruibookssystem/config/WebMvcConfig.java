package com.zhangruibookssystem.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path staticPath = Paths.get("src", "main", "resources", "static").toAbsolutePath().normalize();
        String staticLocation = "file:" + staticPath.toString().replace("\\", "/");
        
        registry.addResourceHandler("/img/**")
                .addResourceLocations(staticLocation + "/img/")
                .setCachePeriod(3600);
    }
}