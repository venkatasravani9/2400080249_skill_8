package com.example.productsearch.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.productsearch.entity.Product;
import com.example.productsearch.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductRepository repo;

    @PostMapping
    public Product addProduct(@RequestBody Product p){
        return repo.save(p);
    }

    @GetMapping("/category/{category}")
    public List<Product> category(@PathVariable String category){
        return repo.findByCategory(category);
    }

    @GetMapping("/filter")
    public List<Product> filter(@RequestParam double min,@RequestParam double max){
        return repo.findByPriceBetween(min,max);
    }

    @GetMapping("/sorted")
    public List<Product> sorted(){
        return repo.sortByPrice();
    }

    @GetMapping("/expensive/{price}")
    public List<Product> expensive(@PathVariable double price){
        return repo.findExpensiveProducts(price);
    }
}