package com.codefactory.userservice.application.service;

import com.codefactory.userservice.application.dto.TokenInfo;

public interface TokenGenerateService {
    TokenInfo generate(String username, String password);
}
