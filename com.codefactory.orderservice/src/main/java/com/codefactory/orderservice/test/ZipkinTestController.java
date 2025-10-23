package com.codefactory.orderservice.test;

import com.codefactory.orderservice.order.infrastructure.client.ProductServiceClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/test/zipkin")
public class ZipkinTestController {

    private final ProductServiceClient client;

    @GetMapping
    public void test() {
        String result = client.getProduct(1L);
        log.info("응답:{}", result);
    }
}
