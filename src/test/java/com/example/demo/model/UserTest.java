package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class UserTest {

    @Test
    void testUserConstructor_notNull() {
        User user = new User(1, "Alice", "Boston");
        assertNotNull(user);
    }

    @Test
    void testUserConstructor_idIsSet() {
        User user = new User(1, "Alice", "Boston");
        assertEquals(1, user.getId());
    }

    @Test
    void testUserConstructor_nameIsSet() {
        User user = new User(1, "Alice", "Boston");
        assertEquals("Alice", user.getName());
    }

    @Test
    void testUserConstructor_addressIsSet() {
        User user = new User(1, "Alice", "Boston");
        assertEquals("Boston", user.getAddress());
    }

    @Test
    void testSetId() {
        User user = new User(1, "Alice", "Boston");
        user.setId(99);
        assertEquals(99, user.getId());
    }

    @Test
    void testSetName() {
        User user = new User(1, "Alice", "Boston");
        user.setName("Bob");
        assertEquals("Bob", user.getName());
    }

    @Test
    void testSetAddress() {
        User user = new User(1, "Alice", "Boston");
        user.setAddress("Chicago");
        assertEquals("Chicago", user.getAddress());
    }
}
