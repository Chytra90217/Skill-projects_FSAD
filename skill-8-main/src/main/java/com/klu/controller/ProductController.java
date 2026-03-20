package com.klu.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.klu.model.Product;
import com.klu.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Insert Product
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product p) {
        return service.addProduct(p);
    }


    // Category search
    @GetMapping("/category/{category}")
    public List<Product> getCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }


    // Price filter
    @GetMapping("/filter")
    public List<Product> filterPrice(
            @RequestParam double min,
            @RequestParam double max) {

        return service.filterPrice(min,max);
    }


    // Sort by price
    @GetMapping("/sorted")
    public List<Product> sortedProducts() {
        return service.sortedProducts();
    }


    // Expensive products
    @GetMapping("/expensive/{price}")
    public List<Product> expensive(@PathVariable double price) {
        return service.expensiveProducts(price);
    }

}