package com.yash.ohsb.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemDTO {
    private Integer id;
    private Integer productId;
    private String name;  // Product name
    private String brand; // Product brand
    private BigDecimal price;
    private Integer quantity;
    private String description; // Product description
    private byte[] imageData;   // Product image data
    private String imageType;   // Product image type
}