package com.example.demo.repo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.demo.model.User;

public class UserImpleTest {

    private UserImple repo;

    @BeforeEach
    void setUp() {
        repo = new UserImple();
    }

    @Test
    void testFindById_returnsNotNull() {
        User user = repo.findById(101);
        assertNotNull(user);
    }

    @Test
    void testFindById_returnsCorrectId() {
        User user = repo.findById(101);
        assertEquals(101, user.getId());
    }

    @Test
    void testFindById_returnsCorrectName() {
        User user = repo.findById(101);
        assertEquals("Johny", user.getName());
    }

    @Test
    void testFindById_returnsCorrectAddress() {
        User user = repo.findById(101);
        assertEquals("New York", user.getAddress());
    }
}
