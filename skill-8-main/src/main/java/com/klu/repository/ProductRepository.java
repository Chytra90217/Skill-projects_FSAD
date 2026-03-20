package com.klu.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.util.*;

import com.klu.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {

    // Derived Query Methods

    List<Product> findByCategory(String category);

    List<Product> findByPriceBetween(double min,double max);


    // JPQL Queries

    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortByPrice();


    @Query("SELECT p FROM Product p WHERE p.price > :price")
    List<Product> findExpensiveProducts(double price);


    @Query("SELECT p FROM Product p WHERE p.category = :category")
    List<Product> getProductsByCategory(String category);

}