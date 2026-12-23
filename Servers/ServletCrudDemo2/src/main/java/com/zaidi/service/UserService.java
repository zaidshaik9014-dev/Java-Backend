package com.zaidi.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.zaidi.model.User;

public class UserService {

    private Map<Integer, User> userDB;

    public UserService() {
        userDB = new HashMap<>();
    }

    public User createUser(User userReq) {
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }

    public List<User> getAllUsers() {
        return (List<User>) userDB.values();
    }

    public User getUserById(Integer id) {
        return userDB.getOrDefault(id, null);
    }    
}
