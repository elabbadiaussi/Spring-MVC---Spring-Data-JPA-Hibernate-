package com.elabbadi.demo;

import com.elabbadi.demo.entities.Product;
import com.elabbadi.demo.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration; // ✅ AJOUTER
import org.springframework.context.annotation.Bean;

@SpringBootApplication(exclude = {
    SecurityAutoConfiguration.class,
    UserDetailsServiceAutoConfiguration.class  
})
public class ProductsManagementsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductsManagementsApplication.class, args);
    }

    @Bean
    public CommandLineRunner start(ProductRepository productRepository){
        return args -> {
            productRepository.save(Product.builder()
                    .name("Computer").price(777).quantity(4).build());
            productRepository.save(Product.builder()
                    .name("Tablette").price(555).quantity(2).build());
            productRepository.save(Product.builder()
                    .name("Smartphone").price(500).quantity(2).build());

            productRepository.findAll().forEach(p -> {
                System.out.println(p.toString());
            });
        };
    }
}