package com.codegnan.dao;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.UserNotFoundException;
import com.codegnan.model.User;

public class UserDaoImpl implements UserDao {

    List<User> userList = new ArrayList<>();

    @Override
    public void register(User user) {
        userList.add(user);
    }

    @Override
    public User login(String username, String password) throws UserNotFoundException {
        for (User u : userList) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }
        throw new UserNotFoundException("Invalid username or password!");
    }

    @Override
    public User findByUsername(String username) throws UserNotFoundException {
        for (User u : userList) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        throw new UserNotFoundException("User not found with username: " + username);
    }
}