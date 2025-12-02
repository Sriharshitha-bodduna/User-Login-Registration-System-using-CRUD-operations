package com.codegnan.service;

import com.codegnan.exceptions.UserNotFoundException;
import com.codegnan.model.User;

public interface UserService {
    void registerUser(User user);
    User loginUser(String username, String password) throws UserNotFoundException;
    User getUser(String username) throws UserNotFoundException;
}
