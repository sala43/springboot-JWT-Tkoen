package com.example.jwtproject.service;

import com.example.jwtproject.entity.Student;
import com.example.jwtproject.entity.User;

public interface UserService {
    public User getUserById(long id);
    public User createUser(User user);
}
