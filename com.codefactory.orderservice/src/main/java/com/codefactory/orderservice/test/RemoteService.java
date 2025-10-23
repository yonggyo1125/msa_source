package com.codefactory.orderservice.test;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class RemoteService {
    private final Logger log = LoggerFactory.getLogger(RemoteService.class);

    // 회로 차단기 예시
    @CircuitBreaker(name="my-service", fallbackMethod = "cbFallback")
    public String process(int num) {
        if (num == 10) {
            throw new RuntimeException("예외발생");
        }

        return "처리 성공: " + num;
    }


    public String cbFallback(int num, Throwable ex) {
        return "대체 메세지:" + num;
    }


    // 재시도 예시
    @Retry(name="my-service2", fallbackMethod = "retryFallback")
    public String retryProcess(int num) {
        if (num == 10) {
            throw new RuntimeException("예외발생");
        }

        return "처리 성공: " + num;
    }

    public String retryFallback(int num, Exception e) {
        log.error("재시도 Fallback: num - {}, error: {}", num, e.toString());

        return "재시도: " + num;
    }

    // 벌크헤드 예시
    @Bulkhead(name="my-service3", fallbackMethod = "bulkheadFallback", type= Bulkhead.Type.THREADPOOL)
    public String bulkheadProcess(int num) {
        return "처리 성공: " + num;
    }

    public String bulkheadFallback(int num, Exception e) {
        log.error("벌크헤드 Fallback: num - {}, error: {}", num, e.toString());
        return "서비스 바쁨 / " + num;
    }

    // 속도 제한 예시
    @RateLimiter(name="my-service4", fallbackMethod = "rateLimitFallback")
    public String rateLimitProcess(int num) {
        return "처리 성공: " + num;
    }

    public String rateLimitFallback(int num, RequestNotPermitted e) {
        log.error("속도 제한 Fallback: num - {}, error: {}", num, e.toString());
        return "요청이 너무 많습니다 / " + num;
    }
}
