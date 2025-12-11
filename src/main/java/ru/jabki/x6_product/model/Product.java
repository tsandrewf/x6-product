package ru.jabki.x6_product.model;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Builder
public class Product implements Serializable {

    private Long id;
    private String name;
    private BigDecimal price;
    private String article;
    private Integer length;
    private Integer width;
    private Integer height;
    private Integer weight;
}
