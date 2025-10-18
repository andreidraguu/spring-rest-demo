package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET /api/products
    @GetMapping
    public List<Product> all() {
        return service.list();
    }

    // GET /api/products/{id}
    @GetMapping("/{id}")
    public Product one(@PathVariable Long id) {
        return service.get(id);
    }

    // POST /api/products
    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.create(product);
    }

    // DELETE /api/products/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
