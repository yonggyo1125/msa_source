package com.codefactory.orderservice.test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestClientTest {
    @Autowired
    TestClient client;

    @Test
    void test() {
        TestResponse res = client.getTodo(1L);
        System.out.println(res);
    }
}
