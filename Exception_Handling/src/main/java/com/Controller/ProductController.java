package com.Controller;

import java.util.*;

import com.Entity.Product;
import com.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {
    @Autowired
    private ProductService service;

    @PostMapping("/save")
    public String save(@RequestBody Product p) {
        return service.save(p);
    }

    @GetMapping("/findall")
    public List<Product> findall() {
        return service.findall();
    }

    @GetMapping("/findbyid")
    public Product fidnbyid(@RequestParam long id) {
        return service.findbyid(id);
    }

    @DeleteMapping("/delbyid")
    public String delbyid(@RequestParam long id) {
        return service.delbyid(id);
    }
}
