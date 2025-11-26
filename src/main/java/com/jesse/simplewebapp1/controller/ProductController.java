package com.jesse.simplewebapp1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jesse.simplewebapp1.model.Product;
import com.jesse.simplewebapp1.service.ProductService;


@RestController
public class ProductController {
    //
    @Autowired
    ProductService service;

    @RequestMapping("/products")
    public List<Product> getProducts(){
        return service.getproducts();
    }

    @GetMapping("/products/{prodId}")
    public Product getProductById(@PathVariable("prodId") int prodId){
        return service.getProductById(prodId);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product prod){
        System.out.println(prod);
        service.addProducts(prod);
    }
    @PutMapping("/products")
    public void updateProducts(@RequestBody Product prod){
        service.updateProducts(prod);
    }
    @DeleteMapping("/products/{prodId}")
    public void deleteProducts(@PathVariable("prodId") int prodId){
        service.deleteProducts(prodId);
    }
}
