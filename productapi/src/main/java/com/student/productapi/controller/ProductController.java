package com.student.productapi.controller;

import com.student.productapi.model.Product;
import com.student.productapi.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Add product
    @PostMapping
    public ResponseEntity<Product> add(@RequestBody Product p) {
        return ResponseEntity.ok(service.add(p));
    }

    // /products/category/{category}
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> category(@PathVariable String category) {
        return ResponseEntity.ok(service.getByCategory(category));
    }

    // /products/filter?min=&max=
    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filter(
            @RequestParam double min,
            @RequestParam double max) {
        return ResponseEntity.ok(service.getByPrice(min, max));
    }

    // /products/sorted
    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> sorted() {
        return ResponseEntity.ok(service.getSorted());
    }

    // /products/expensive/{price}
    @GetMapping("/expensive/{price}")
    public ResponseEntity<List<Product>> expensive(@PathVariable double price) {
        return ResponseEntity.ok(service.getExpensive(price));
    }
}