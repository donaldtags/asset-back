/*
package com.asset_manager.backend.service;

import com.asset_manager.backend.dto.AuthResponse;
import com.asset_manager.backend.dto.LoginRequest;
import com.asset_manager.backend.dto.RegisterRequest;
import com.asset_manager.backend.entity.User;
import com.asset_manager.backend.repository.UserRepository;
import com.asset_manager.backend.security.JwtUtils;
import com.asset_manager.backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.asset_manager.backend.repository.RoleRepository;
import com.asset_manager.backend.entity.Role;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse register(RegisterRequest request) {
        var user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        
        userRepository.save(user);
        var token = jwtUtils.generateToken(user);
        
        return AuthResponse.builder()
                .token(token)
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        
        var user = userRepository.findByUsername(request.getUsername())
                .orElseThrow();
        var token = jwtUtils.generateToken(user);
        
        return AuthResponse.builder()
                .token(token)
                .build();
    }
}*/


package com.asset_manager.backend.service;

import com.asset_manager.backend.dto.AuthResponse;
import com.asset_manager.backend.dto.LoginRequest;
import com.asset_manager.backend.dto.RegisterRequest;
import com.asset_manager.backend.entity.Role;
import com.asset_manager.backend.entity.User;
import com.asset_manager.backend.repository.RoleRepository;
import com.asset_manager.backend.repository.UserRepository;
import com.asset_manager.backend.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse register(RegisterRequest request) {
        // Fetch default role
        Role defaultRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new RuntimeException("Default role USER not found"));

        // Create user with role
        var user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(defaultRole)  // ✅ Assign default role
                .build();

        userRepository.save(user);

        var token = jwtUtils.generateToken(user);

        return AuthResponse.builder()
                .token(token)
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        var user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        var token = jwtUtils.generateToken(user);

        return AuthResponse.builder()
                .token(token)
                .build();
    }
}
