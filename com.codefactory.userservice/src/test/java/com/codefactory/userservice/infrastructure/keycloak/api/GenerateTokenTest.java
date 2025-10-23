package com.codefactory.userservice.infrastructure.keycloak.api;

import com.codefactory.userservice.application.service.TokenGenerateService;
import com.codefactory.userservice.application.dto.TokenInfo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class GenerateTokenTest {
    @Autowired
    TokenGenerateService generateToken;

    @Test
    @DisplayName("keycloak에 Direct Access Grants 방식으로 정상 토큰 발급 테스트")
    void generateTokenTest() {
        TokenInfo tokenInfo = generateToken.generate("user001", "y10l10!8");
        System.out.println(tokenInfo);
    }
}
