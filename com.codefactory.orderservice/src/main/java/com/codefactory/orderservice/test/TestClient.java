package com.codefactory.orderservice.test;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="json-test", url="https://jsonplaceholder.typicode.com")
public interface TestClient {
    @GetMapping("/todos/{id}")
    TestResponse getTodo(@PathVariable("id") Long id);
}
