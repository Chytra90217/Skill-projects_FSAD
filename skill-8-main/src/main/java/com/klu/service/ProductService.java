package com.klu.service;

import org.springframework.stereotype.Service;
import java.util.*;

import com.klu.model.Product;
import com.klu.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product addProduct(Product p) {
        return repo.save(p);
    }

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Product> filterPrice(double min,double max) {
        return repo.findByPriceBetween(min,max);
    }

    public List<Product> sortedProducts() {
        return repo.sortByPrice();
    }

    public List<Product> expensiveProducts(double price) {
        return repo.findExpensiveProducts(price);
    }
}