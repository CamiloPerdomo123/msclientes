package com.ms.msclientes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class MsclientesApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsclientesApplication.class, args);
    }

}
