package com.Service;

import java.util.*;

import com.Entity.Product;
import com.Exception.DuplicateProductException;
import com.Exception.ProductNotFoundException;
import com.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository presp;

    public String save(Product p) {
        if (presp.findByName(p.getName()).isPresent()) {
            throw new DuplicateProductException("Product by the name" + p.getName() + " Is Already available");
        }
        presp.save(p);
        return "Record saved successfully____";
    }

    public List<Product> findall() {
        return presp.findAll();
    }

    public Product findbyid(long id) {
        return presp.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product with the" + id + "is not found"));
    }


    public String delbyid(long id) {
        Product p = presp.findById(id).orElse(null);
        if (p != null) {
            presp.delete(p);
            return "Record deleted successfully___";
        } else {
            return "Not Found";
        }
    }

}
