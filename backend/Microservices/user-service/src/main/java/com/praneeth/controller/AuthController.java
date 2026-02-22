package com.praneeth.controller;

import com.praneeth.payload.dto.LoginDTO;
import com.praneeth.payload.dto.SignUpDTO;
import com.praneeth.payload.response.AuthResponse;
import com.praneeth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(
            @RequestBody SignUpDTO req) throws Exception {
        AuthResponse res = authService.signup(req);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginDTO req) throws Exception {
        AuthResponse res = authService.login(req.getEmail(),req.getPassword());
        return ResponseEntity.ok(res);
    }


    @GetMapping("/access-token/refresh-token/{refreshToken}")
    public ResponseEntity<AuthResponse> getAccessToken(
            @PathVariable String refreshToken) throws Exception {
        AuthResponse res = authService.getAccessTokenFromRefreshToken(refreshToken);
        return ResponseEntity.ok(res);
    }
}
