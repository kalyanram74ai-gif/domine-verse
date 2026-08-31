package com.domainverse.service;

import com.domainverse.dto.AuthRequest;
import com.domainverse.dto.AuthResponse;
import com.domainverse.dto.RegisterRequest;
import com.domainverse.dto.UserDto;

public interface AuthService {

    AuthResponse login(AuthRequest request);

    AuthResponse register(RegisterRequest request);

    UserDto getCurrentUser();

    AuthResponse refreshToken(String refreshToken);
}
