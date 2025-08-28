package com.service.inventory.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Product {
    @Id
    private Integer productId;
    private String productName;
    private String productCategory;
    private Integer currentStock;
    // minimum stock at which we should reorder a product
    private Integer reorderThreshold;
    // total time taken for the product to get restocked once the order is placed
    private Integer leadTimeDays;
}
