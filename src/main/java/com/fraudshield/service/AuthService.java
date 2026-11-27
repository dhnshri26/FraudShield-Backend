
package com.fraudshield.service;

import com.fraudshield.dto.AuthResponse;
import com.fraudshield.dto.LoginRequest;
import com.fraudshield.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
