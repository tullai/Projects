package com.service.inventory.controller;

import com.service.inventory.error.InvalidAccessException;
import com.service.inventory.model.Product;
import com.service.inventory.model.ProductForecast;
import com.service.inventory.service.JWTService;
import com.service.inventory.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @Autowired
    ProductService productService;

    @Autowired
    JWTService jwtService;

    @PostMapping("/api/products")
    public Product createProduct(@RequestBody Product product, @RequestHeader("Authorization") String authHeader) throws InvalidAccessException {
        String token = authHeader.startsWith("Bearer ")? authHeader.substring(7): null;

        if(token == null || jwtService.getUserRole(token).equals("USER")) {
            throw new InvalidAccessException("Unauthorized Access, Only Admin can access this API");
        }
        return productService.createProduct(product);
    }

    @GetMapping("/api/products/{id}")
    public ProductForecast getProduct(@PathVariable("id") Integer id) {
        return productService.getProduct(id);
    }
}
