package com.service.inventory.service;

import com.service.inventory.model.Product;
import com.service.inventory.model.ProductForecast;
import com.service.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService{

    private static final Long DURATION = 60*60*24*1000L;

    @Autowired
    ProductRepository productRepository;

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public ProductForecast getProduct(int productId) {
        Optional<Product> product = productRepository.findById(productId);
        //TODO recompute forcast data before sending the product
        return ProductForecast.builder()
                .product(product.orElse(null))
                .forecastedSales(0)
                .forecastStartDate(System.currentTimeMillis() - DURATION)
                .forecastEndDate((System.currentTimeMillis()))
                .build();
    }
}
