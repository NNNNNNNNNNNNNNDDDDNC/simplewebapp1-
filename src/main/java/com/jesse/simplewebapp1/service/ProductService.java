package com.jesse.simplewebapp1.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.jesse.simplewebapp1.model.Product;



@Service
public class ProductService {
    
    List<Product> products = new ArrayList<>(Arrays.asList(new Product(101, "Iphone", 980), new Product(102, "Samsung", 950)));
    // made it an arrwaylist so that it would be mutable as opposed to the regular list that is immutable, so that the POST requests can be accepted

    public List<Product> getproducts(){
        return products;
    }

    public Product getProductById(int prodId) {
        return products.stream()
        .filter(p -> p.getProdId() == prodId)
        .findFirst()
        .orElseThrow(() -> new RuntimeException("-------Product not found--------"));
        // .orElseThrow(() -> new RuntimeException("Product not found"));
    }
    
    public void addProducts(Product prod){
        products.add(prod);
    }

    public void updateProducts(Product prod){
        for (Product product : products) {
            if (prod.getProdId() == product.getProdId()) {
                product.setPrice(prod.getPrice());
                product.setProdName(prod.getProdName());
            }
        }
    }

    public void deleteProducts(int prodId) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProdId() == prodId) {
                products.remove(i);
            }
        }
        
    }
}
