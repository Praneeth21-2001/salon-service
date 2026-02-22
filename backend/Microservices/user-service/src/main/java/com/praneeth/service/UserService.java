package com.praneeth.service;

import com.praneeth.exception.UserException;
import com.praneeth.model.User;

import java.util.List;

public interface UserService {

    User createUser(User user);
    User getUserById(Long id) throws UserException;
    List<User> getAllUsers();
    void deleteUser(Long id) throws UserException;
    User updateUser(Long id, User user) throws UserException;
    User getUserFromJWT(String jwt) throws Exception;

}
