package com.praneeth.service.client;

import com.praneeth.payload.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient("USER-SERVICE")
public interface UserFeignClient {
    @GetMapping("api/users/profile")  // ✅ FIXED: /api/users (no duplicate path)
    public ResponseEntity<UserDTO> getUserProfile(@RequestHeader("Authorization") String jwt) throws Exception;

    @GetMapping("api/users/{id}")  // ✅ FIXED: /api/users/{id}
    public ResponseEntity<UserDTO> getUserById(@PathVariable("id") Long id) throws Exception;
}
