package com.example.demo.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.model.User;
import com.example.demo.services.UserService;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    void testGetUser_returnsOkStatus() throws Exception {
        when(userService.getService(101)).thenReturn(new User(101, "Johny", "New York"));

        mockMvc.perform(get("/api/users/101"))
               .andExpect(status().isOk());
    }

    @Test
    void testGetUser_returnsCorrectId() throws Exception {
        when(userService.getService(101)).thenReturn(new User(101, "Johny", "New York"));

        mockMvc.perform(get("/api/users/101"))
               .andExpect(jsonPath("$.id").value(101));
    }

    @Test
    void testGetUser_returnsCorrectName() throws Exception {
        when(userService.getService(101)).thenReturn(new User(101, "Johny", "New York"));

        mockMvc.perform(get("/api/users/101"))
               .andExpect(jsonPath("$.name").value("Johny"));
    }

    @Test
    void testGetUser_returnsCorrectAddress() throws Exception {
        when(userService.getService(101)).thenReturn(new User(101, "Johny", "New York"));

        mockMvc.perform(get("/api/users/101"))
               .andExpect(jsonPath("$.address").value("New York"));
    }

    @Test
    void testGetUser_differentUser() throws Exception {
        when(userService.getService(5)).thenReturn(new User(5, "Alice", "Boston"));

        mockMvc.perform(get("/api/users/5"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(5))
               .andExpect(jsonPath("$.name").value("Alice"))
               .andExpect(jsonPath("$.address").value("Boston"));
    }
}
