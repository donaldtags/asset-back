/*

package com.asset_manager.backend.security;

import com.asset_manager.backend.service.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
@RequiredArgsConstructor

public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final UserDetailsServiceImpl userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors().and()
                .csrf().disable()
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/auth/login").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/assets/**"). permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/users/**").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/users/all").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/roles/**").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/assets/**").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/assets/all").permitAll()
                        .requestMatchers("/api/users").permitAll()
                        .requestMatchers("/api/users/**").permitAll()

                        .requestMatchers(HttpMethod.POST,"/api/roles/**").permitAll()
                        .requestMatchers(HttpMethod.PUT,"/api/assets/**").permitAll()
                        .requestMatchers(HttpMethod.PUT,"/api/users/**").permitAll()
                        .requestMatchers(HttpMethod.PUT,"/api/roles/**").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/categories/**").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/categories/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,"/api/categories/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,"/api/categories/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,"/api/users/**").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/categories/all").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/categories/all/assets").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/statuses/**").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/users").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/locations/**").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/locations/**").permitAll()
                        .requestMatchers("/api/dashboard/**").permitAll()
                        .requestMatchers("/api/dashboard/all").permitAll()
                        .requestMatchers("/api/dashboard/**").permitAll()
                        .requestMatchers("/api/assignments/latest").permitAll()
                        .requestMatchers("/dashboard/**").permitAll()
                        .requestMatchers("/assignments/**").permitAll()
                        .requestMatchers("/api/departments/**").permitAll()
                        .requestMatchers("/api/departments/all").permitAll()
                        .requestMatchers("/api/departments/all/assets").permitAll()
                        .requestMatchers("/api/departments/all/users").permitAll()
                        .requestMatchers("/api/departments/all/roles").permitAll()
                        .requestMatchers("/api/users/all").permitAll()
                        .requestMatchers("/api/dashboard/stats/**").permitAll()
                        .requestMatchers("/api/dashboard/assets/**").permitAll()
                        .requestMatchers("/api/dashboard/stats/all").permitAll()
                        .requestMatchers("/api/dashboard/assets/all").permitAll()
                        .requestMatchers("/api/roles/all").permitAll()
                        */
/*hasAnyRole("ADMIN", "USER") on users changed this code to remove ro;es and rights*//*

                        .requestMatchers("/api/assets/**").permitAll()
                        .requestMatchers("/api/dashboard/stats").permitAll()
                        .requestMatchers("/api/dashboard/assets").permitAll()
                        .requestMatchers("/api/dashboard/users").permitAll()
                        .requestMatchers("/api/dashboard/roles").permitAll()
                        .requestMatchers("/api/departments/**").permitAll()
                        .requestMatchers("/api/users/**").permitAll()
                        .requestMatchers("/api/roles/**").permitAll()
                        .requestMatchers("/api/statuses/**").permitAll()
                        .requestMatchers("/api/locations/**").permitAll()


                        .anyRequest().authenticated()
                )


                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http)
            throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
                .userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder())
                .and()
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
}


*/



package com.asset_manager.backend.security;

import com.asset_manager.backend.service.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final UserDetailsServiceImpl userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors().and()
                .csrf().disable()
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Your authorization matchers:
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/assets/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/users/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/users/all").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/roles/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/assets/**").permitAll()
                        .requestMatchers("/api/users").permitAll()
                        .requestMatchers("/api/users/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/assets/**").permitAll()
                        
                        .requestMatchers(HttpMethod.PUT, "/api/users/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/roles/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/roles/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/categories/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/categories/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/categories/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/categories/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/users/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/categories/all").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/categories/all/assets").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/statuses/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/locations/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/locations/**").permitAll()
                        .requestMatchers("/api/dashboard/**").permitAll()
                        .requestMatchers("/api/assignments/latest").permitAll()
                        .requestMatchers("/dashboard/**").permitAll()
                        .requestMatchers("/assignments/**").permitAll()
                        .requestMatchers("/api/departments/**").permitAll()
                        .requestMatchers("/api/departments/all").permitAll()
                        .requestMatchers("/api/departments/all/assets").permitAll()
                        .requestMatchers("/api/departments/all/users").permitAll()
                        .requestMatchers("/api/departments/all/roles").permitAll()
                        .requestMatchers("/api/users/all").permitAll()
                        .requestMatchers("/api/dashboard/stats/**").permitAll()
                        .requestMatchers("/api/dashboard/assets/**").permitAll()
                        .requestMatchers("/api/dashboard/stats/all").permitAll()
                        .requestMatchers("/api/dashboard/assets/all").permitAll()
                        .requestMatchers("/api/roles/all").permitAll()
                        .requestMatchers("/api/assets/**").permitAll()
                        .requestMatchers("/api/dashboard/stats").permitAll()
                        .requestMatchers("/api/dashboard/assets").permitAll()
                        .requestMatchers("/api/dashboard/users").permitAll()
                        .requestMatchers("/api/dashboard/roles").permitAll()
                        .requestMatchers("/api/statuses/**").permitAll()
                        .requestMatchers("/api/locations/**").permitAll()
                        .anyRequest().authenticated()
                );

        // No explicit anonymous() call needed; it's enabled by default.

        http.authenticationProvider(authenticationProvider());
        http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
                .userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder())
                .and()
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
}
