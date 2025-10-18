package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo){
        this.repo = repo;
    }

    public List<Product> list() {
        return repo.findAll();
    }
    public Product create(Product p){
        return repo.save(p);
    }
    public Product get(long id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Long id){
        repo.deleteById(id);
    }

}
