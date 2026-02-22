package com.praneeth.service;

import com.praneeth.payload.dto.SignUpDTO;
import com.praneeth.payload.response.AuthResponse;

public interface AuthService {

    AuthResponse login(String email,String password) throws Exception;
    AuthResponse signup(SignUpDTO req) throws Exception;
    AuthResponse getAccessTokenFromRefreshToken(String refreshToken) throws Exception;
}
