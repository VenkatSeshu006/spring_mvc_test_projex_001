package com.example.demo.repo;

import com.example.demo.model.User;

public interface UserRepo {

    public User findById(int id);
}
