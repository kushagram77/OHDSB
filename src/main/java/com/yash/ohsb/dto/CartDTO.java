package com.yash.ohsb.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CartDTO {
    private Integer userId;
    private List<CartItemDTO> items;
    private BigDecimal total;
}