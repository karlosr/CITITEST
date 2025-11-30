package com.codility.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import javax.sql.DataSource;
import org.springframework.boot.jdbc.DataSourceBuilder;
import jakarta.annotation.PostConstruct;
import java.io.File;

@Configuration
public class DatabaseConfig {

    @PostConstruct
    public void createDataDirectory() {
        File dataDir = new File("./data");
        if (!dataDir.exists()) {
            dataDir.mkdirs();
            System.out.println("Directorio de datos creado: " + dataDir.getAbsolutePath());
        }
    }
}