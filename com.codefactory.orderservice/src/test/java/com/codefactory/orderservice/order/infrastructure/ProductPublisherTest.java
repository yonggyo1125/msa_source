package com.codefactory.orderservice.order.infrastructure;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class ProductPublisherTest {
    @Autowired
    ProductPublisher productPublisher;

    @Test
    void test() {
        ProductMessage message = new ProductMessage(1L, "테스트 상품 메세지", LocalDateTime.now());

        productPublisher.publish(message);
    }
}
