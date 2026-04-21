package org.example.ss12_bai1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Ss12Bai1Application {

    public static void main(String[] args) {
        SpringApplication.run(Ss12Bai1Application.class, args);
    }

    @Bean
    public CommandLineRunner run() {
        return args -> System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }
}