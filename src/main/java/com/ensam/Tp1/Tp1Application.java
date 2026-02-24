package com.ensam.Tp1;

import com.ensam.Tp1.model.Product;
import com.ensam.Tp1.repository.ProductRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Tp1Application {

    public static void main(String[] args) {
        SpringApplication.run(Tp1Application.class, args);
    }
    @Bean
    ApplicationRunner start(ProductRepository repository) {
        return args -> {
            repository.save(new Product("phone", 1000.8));
            repository.save(new Product("TV", 100.45));
        };
    }


}
