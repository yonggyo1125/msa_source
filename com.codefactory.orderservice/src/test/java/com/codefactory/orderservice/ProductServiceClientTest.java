package com.codefactory.orderservice;

import com.codefactory.orderservice.order.infrastructure.client.ProductServiceClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ProductServiceClientTest {
    @Autowired
    ProductServiceClient client;

    @Test
    void test() {
        String res = client.getProduct(111L);
        System.out.println(res);
    }
}
