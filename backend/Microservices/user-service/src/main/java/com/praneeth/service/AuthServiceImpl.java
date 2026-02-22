package com.praneeth.service;

import com.praneeth.model.User;
import com.praneeth.payload.dto.SignUpDTO;
import com.praneeth.payload.response.AuthResponse;
import com.praneeth.payload.response.TokenResponse;
import com.praneeth.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final KeycloakService keycloakService;

    public AuthServiceImpl(UserRepository userRepository, KeycloakService keycloakService) {
        this.userRepository = userRepository;
        this.keycloakService = keycloakService;
    }

    @Override
    public AuthResponse login(String email, String password) throws Exception {
        // 1) Authenticate with Keycloak
        TokenResponse tokenResponse = keycloakService.getAdminAccessToken(
                email,
                password,
                "password",
                null
        );

        // 2) Get user role from DB (FIXED)
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new Exception("User not found in database");
        }

        // 3) Build response
        AuthResponse authResponse = new AuthResponse();
        authResponse.setRefresh_token(tokenResponse.getRefreshToken());
        authResponse.setJwt(tokenResponse.getAccessToken());
        authResponse.setRole(user.getRole());  // ✅ NOW RETURNS ROLE
        authResponse.setMessage("Login Success");

        return authResponse;
    }

    @Override
    public AuthResponse signup(SignUpDTO req) throws Exception {
        // 1) Create user in Keycloak and assign role
        keycloakService.createUser(req);

        // 2) Save business user in MySQL
        User user = new User();
        user.setUsername(req.getUsername());
        user.setFullname(req.getFullName());
        user.setEmail(req.getEmail());
        user.setRole(req.getRole());
        user.setCreatedAt(LocalDateTime.now());
        user.setPassword(req.getPassword());   // ✅ FIXES JPA transaction

        userRepository.save(user);

        // 3) Get tokens for the new user
        TokenResponse tokenResponse = keycloakService.getAdminAccessToken(
                req.getUsername(),
                req.getPassword(),
                "password",
                null
        );

        AuthResponse authResponse = new AuthResponse();
        authResponse.setRefresh_token(tokenResponse.getRefreshToken());
        authResponse.setJwt(tokenResponse.getAccessToken());
        authResponse.setRole(user.getRole());
        authResponse.setMessage("Register Success");

        return authResponse;
    }

    @Override
    public AuthResponse getAccessTokenFromRefreshToken(String refreshToken) throws Exception {
        TokenResponse tokenResponse = keycloakService.getAdminAccessToken(
                null,
                null,
                "refresh_token",
                refreshToken
        );

        AuthResponse authResponse = new AuthResponse();
        authResponse.setRefresh_token(tokenResponse.getRefreshToken());
        authResponse.setJwt(tokenResponse.getAccessToken());
        authResponse.setMessage("Token refreshed successfully");

        return authResponse;
    }
}
