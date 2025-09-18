package com.Repository;

import com.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    //using fields
    Optional<Product> findByName(String name);

    List<Product> findByPrice(double price);

    //combining fields
    List<Product> findByNameAndPrice(String name, double price);

    //using operator
    List<Product> findByPriceGreaterThan(double price);

    List<Product> findByNameContaining(String name);
}
