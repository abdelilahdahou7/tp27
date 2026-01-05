package com.example.pricing;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ThreadLocalRandom;

@RestController
public class PricingController {

    @GetMapping("/prices/{id}")
    public Price getPrice(@PathVariable Long id) throws InterruptedException {
        // Simulate some latency for resilience testing later
        // Thread.sleep(new Random().nextInt(500));

        double originalPrice = ThreadLocalRandom.current().nextDouble(10, 100);
        double discount = ThreadLocalRandom.current().nextDouble(0, 20);

        return Price.builder()
                .bookId(id)
                .price(originalPrice)
                .discountPrice(Math.max(0, originalPrice - discount))
                .build();
    }
}
