package com.asset_manager.backend.service;

import com.asset_manager.backend.dto.AuthResponse;
import com.asset_manager.backend.dto.LoginRequest;
import com.asset_manager.backend.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}