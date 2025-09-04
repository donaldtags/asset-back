package com.asset_manager.backend.config;

import com.asset_manager.backend.entity.Role;
import com.asset_manager.backend.entity.User;
import com.asset_manager.backend.repository.RoleRepository;
import com.asset_manager.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("donald").isEmpty()) {
            Role adminRole = roleRepository.findByName("ADMIN").stream().findFirst()
                    .orElseThrow(() -> new RuntimeException("Admin role not found"));

            User admin = new User();
            admin.setUsername("donald");
            admin.setEmail("donald@apex.co.zw");
            admin.setPassword(passwordEncoder.encode("Keylog20"));
            admin.setRole(adminRole);
            userRepository.save(admin);
        }

    }
}
