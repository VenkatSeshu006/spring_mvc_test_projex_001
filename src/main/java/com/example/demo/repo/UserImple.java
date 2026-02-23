package com.example.demo.repo;

import org.springframework.stereotype.Repository;
import com.example.demo.model.User;

@Repository
public class UserImple implements UserRepo {
    @Override
    public User findById(int id) {
        return new User(id, "Johny", "New York");
    }
}
