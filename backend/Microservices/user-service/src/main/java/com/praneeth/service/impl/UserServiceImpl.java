package com.praneeth.service.impl;

import com.praneeth.exception.UserException;
import com.praneeth.model.User;
import com.praneeth.payload.dto.KeycloakUserDTO;
import com.praneeth.repository.UserRepository;
import com.praneeth.service.KeycloakService;
import com.praneeth.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final KeycloakService keycloakService;

    public UserServiceImpl(UserRepository userRepository, KeycloakService keycloakService) {
        this.userRepository = userRepository;
        this.keycloakService = keycloakService;
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) throws UserException {
        Optional<User> otp = userRepository.findById(id);

        if (otp.isPresent()){
            return otp.get();
        }
        throw new UserException("User Is not present");
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUser(Long id) throws UserException {
        Optional<User> otp = userRepository.findById(id);
        if (otp.isEmpty())
            throw new UserException("User is not exist with this id"+id);

        userRepository.deleteById(otp.get().getId());


    }

    @Override
    public User updateUser(Long id, User user) throws UserException {
        Optional<User> otp = userRepository.findById(id);
        if (otp.isEmpty())
            throw new UserException("User is not found with this id"+id);

        User existingUser = otp.get();

        existingUser.setFullname(user.getFullname());
        existingUser.setPhone(user.getPhone());
        existingUser.setEmail(user.getEmail());
        existingUser.setRole(user.getRole());
        existingUser.setUsername(user.getUsername());

        return userRepository.save(existingUser);
    }

    @Override
    public User getUserFromJWT(String jwt) throws Exception {
        // Remove "Bearer " prefix
        String cleanJwt = jwt.replace("Bearer ", "");

        // Extract username from JWT payload (kkkkkhhhkk)
        String[] parts = cleanJwt.split("\\.");
        String payload = new String(java.util.Base64.getUrlDecoder().decode(parts[1]));
        String username = payload.split("\"preferred_username\":\"")[1].split("\"")[0];

        // Find user by username from DB
        return userRepository.findByUsername(username);
    }

}
