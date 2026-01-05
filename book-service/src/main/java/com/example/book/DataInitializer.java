package com.example.book;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(BookRepository repository) {
        return args -> {
            repository.save(Book.builder().title("Spring Boot in Action").author("Craig Walls").build());
            repository.save(Book.builder().title("Cloud Native Java").author("Josh Long").build());
            repository.save(Book.builder().title("Microservices Patterns").author("Chris Richardson").build());
        };
    }
}
