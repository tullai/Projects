package com.service.inventory.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ProductForecast {
    private Product product;
    private Long forecastStartDate;
    private Long forecastEndDate;
    private Integer forecastedSales;
}
