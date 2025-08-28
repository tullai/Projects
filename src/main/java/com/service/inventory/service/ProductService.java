package com.service.inventory.service;

import com.service.inventory.model.Product;
import com.service.inventory.model.ProductForecast;

public interface ProductService {
    public Product createProduct(Product product);
    public ProductForecast getProduct(int productId);
}
