package com.vistula.crud;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    // Adds some sample customers when the application starts
    @Bean
    public CommandLineRunner loadData(CustomerRepository repository) {
        return args -> {
            repository.save(new Customer("John", "Smith", "john.smith@example.com"));
            repository.save(new Customer("Anna", "Kowalska", "anna.kowalska@example.com"));
            repository.save(new Customer("Johnny", "Bravo", "johnny.bravo@example.com"));
            repository.save(new Customer("Maria", "Nowak", "maria.nowak@example.com"));
        };
    }
}
