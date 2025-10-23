package com.codefactory.orderservice.test;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/test")
public class TestController {
    private final RemoteService service;

    public TestController(RemoteService service) {
        this.service = service;
    }

    @GetMapping("/{num}")
    public String test(@PathVariable("num") int num) {
        return service.process(num);
    }

    @GetMapping("/retry/{num}")
    public String test2(@PathVariable("num") int num) {
        return service.retryProcess(num);
    }

    @GetMapping("/bulkhead/{num}")
    public String test3(@PathVariable("num") int num) {
        return service.bulkheadProcess(num);
    }

    @GetMapping("/ratelimit/{num}")
    public String test4(@PathVariable("num") int num) {
        return service.rateLimitProcess(num);
    }

    @GetMapping("/auth")
    public void test5(@RequestHeader(name="X-User-Id", required = false) String userId,
                        @RequestHeader(name="X-User-Name", required = false) String userName,
                        @RequestHeader(name="X-User-Roles", required = false) List<String> roles) {

        log.info("X-User-Id: {}, X-User-Name: {}, X-User-Roles: {}", userId, userName, roles);

    }
}
