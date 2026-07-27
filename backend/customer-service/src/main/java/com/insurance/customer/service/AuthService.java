package com.insurance.customer.service;

import com.insurance.customer.dto.request.LoginRequest;
import com.insurance.customer.dto.request.RegisterRequest;
import com.insurance.customer.dto.response.LoginResponse;
import com.insurance.customer.dto.response.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);
}
