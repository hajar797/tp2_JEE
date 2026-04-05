package com.example.demo;

import com.example.demo.entities.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

    @Autowired
    private ProductRepository productRepository;

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner start() {
        return args -> {
            productRepository.save(new Product(null, "PC", 9000, 5));
            productRepository.save(new Product(null, "Souris", 200, 50));
            productRepository.save(new Product(null, "Clavier", 300, 30));
        };
    }
}