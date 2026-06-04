package com.rikkeiedu.ss18_b2.service;

import com.rikkeiedu.ss18_b2.entity.Product;
import com.rikkeiedu.ss18_b2.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public Product update(Long id, Product product) {

        Product old = repository.findById(id)
                .orElseThrow();

        old.setName(product.getName());
        old.setDescription(product.getDescription());
        old.setPrice(product.getPrice());
        old.setSize(product.getSize());
        old.setToppings(product.getToppings());

        return repository.save(old);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}