package com.codegnan.dao;

import com.codegnan.exceptions.UserNotFoundException;
import com.codegnan.model.User;

public interface UserDao {
    void register(User user);
    User login(String username, String password) throws UserNotFoundException;
    User findByUsername(String username) throws UserNotFoundException;
}
