package com.example.demo.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.demo.model.User;
import com.example.demo.repo.UserImple;
import com.example.demo.repo.UserRepo;

public class UserServiceTest {

    private UserRepo repo;
    private UserService service;

    @BeforeEach
    void setUp() {
        repo = mock(UserRepo.class);
        service = new UserService(repo);
    }

    @Test
    void testUserService_returnsCorrectUser() {
        UserImple realRepo = new UserImple();
        UserService realService = new UserService(realRepo);
        User user = realService.getService(101);
        assertEquals(101, user.getId());
        assertEquals("Johny", user.getName());
        assertEquals("New York", user.getAddress());
    }

    @Test
    void testGetService_returnsNotNull() {
        when(repo.findById(1)).thenReturn(new User(1, "Alice", "Boston"));
        User user = service.getService(1);
        assertNotNull(user);
    }

    @Test
    void testGetService_returnsCorrectId() {
        when(repo.findById(42)).thenReturn(new User(42, "Bob", "Chicago"));
        User user = service.getService(42);
        assertEquals(42, user.getId());
    }

    @Test
    void testGetService_returnsCorrectName() {
        when(repo.findById(5)).thenReturn(new User(5, "Carol", "Dallas"));
        User user = service.getService(5);
        assertEquals("Carol", user.getName());
    }

    @Test
    void testGetService_returnsCorrectAddress() {
        when(repo.findById(7)).thenReturn(new User(7, "Dave", "Seattle"));
        User user = service.getService(7);
        assertEquals("Seattle", user.getAddress());
    }

    @Test
    void testGetService_callsRepoOnce() {
        when(repo.findById(10)).thenReturn(new User(10, "Eve", "Miami"));
        service.getService(10);
        verify(repo, times(1)).findById(10);
    }
}
