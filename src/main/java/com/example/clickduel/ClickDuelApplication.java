package com.example.clickduel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan  // ESSENCIAL: Faz o Spring escanear filtros com @WebFilter
public class ClickDuelApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClickDuelApplication.class, args);
    }
}
