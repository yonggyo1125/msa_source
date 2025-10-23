package com.codefactory.orderservice.order.infrastructure.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("product-service")
public interface ProductServiceClient {
    @GetMapping("/{productId}/details")
    String getProduct(@PathVariable("productId") Long productId);
}