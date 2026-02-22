package com.praneeth.controller;

import com.praneeth.exception.UserException;
import com.praneeth.model.User;
import com.praneeth.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")  // ✅ FIXED: BASE PATH
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/health")  // ✅ ADDED: Health check
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("USER-SERVICE: Alive!");
    }

    @PostMapping  // ✅ FIXED: /api/users (no duplicate path)
    public ResponseEntity<User> createUser(@RequestBody @Valid User user){
        User createdUser = userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @GetMapping("/profile")  // ✅ FIXED: /api/users (no duplicate path)
    public ResponseEntity<User> getUserProfile(@RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.getUserFromJWT(jwt);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping  // ✅ FIXED: /api/users (no duplicate path)
    public ResponseEntity<List<User>> getUsers(){
        List<User> users = userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/{id}")  // ✅ FIXED: /api/users/{id}
    public ResponseEntity<User> getUserById(@PathVariable("id") Long id) throws Exception {
        User user = userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PutMapping("/{id}")  // ✅ FIXED: /api/users/{id}
    public ResponseEntity<User> updateUserById(@RequestBody User user, @PathVariable Long id) throws Exception {
        User updatedUser = userService.updateUser(id, user);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")  // ✅ FIXED: /api/users/{id}
    public ResponseEntity<String> deleteUserById(@PathVariable Long id) throws Exception {
        userService.deleteUser(id);
        return new ResponseEntity<>("User deleted", HttpStatus.ACCEPTED);
    }
}
