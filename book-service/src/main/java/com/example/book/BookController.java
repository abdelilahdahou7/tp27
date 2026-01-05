package com.example.book;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.transaction.annotation.Transactional;

@RestController
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;
    private final RestTemplate restTemplate;

    @Value("${pricing.service.url}")
    private String pricingServiceUrl;

    @GetMapping("/books/{id}")
    @CircuitBreaker(name = "pricing", fallbackMethod = "getPriceFallback")
    public Book getBookById(@PathVariable Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));

        // Call Pricing Service
        Price price = restTemplate.getForObject(pricingServiceUrl + id, Price.class);

        if (price != null) {
            book.setPrice(price.getPrice());
        }

        return book;
    }

    // Fallback method
    public Book getPriceFallback(Long id, Throwable t) {
        // Return book with default price or indicator
        Book book = bookRepository.findById(id).orElse(new Book());
        book.setPrice(-1.0); // Indicate unavailable price
        return book;
    }

    // Configurable endpoint for Docker testing later (to switch URL based on env)
    // For now we hardcoded localhost:8081 but we will change this in Step 5/6
}
