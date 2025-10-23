package com.codefactory.productservice.product.infrastructure;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductMessage {
    private Long id;
    private String content;
    private LocalDateTime createdAt;
}
