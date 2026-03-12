package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    void shouldReturnUsers() throws Exception {

        User user = new User();
        user.setEmail("user@test.com");

        when(userService.getUsers(null))
                .thenReturn(List.of(user));

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("user@test.com"));
    }

    @Test
    void shouldFilterUsersByEmailContains() throws Exception {

        User user = new User();
        user.setEmail("test@mail.com");
        user.setName("Test User");
        user.setPassword("123456");

        when(userService.getFilteredUsers("email co mail"))
                .thenReturn(List.of(user));

        mockMvc.perform(get("/users")
                .param("filter", "email co mail")
                .param("sortedBy", "name"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("test@mail.com"))
                .andExpect(jsonPath("$[0].name").value("Test User"));
    }

    @Test
    void shouldReturnSortedUsers() throws Exception {

        User user = new User();
        user.setPassword("123456");
        user.setEmail("user@mail.com");
        user.setName("Carlos");

        when(userService.getUsers("name"))
                .thenReturn(List.of(user));

        mockMvc.perform(get("/users")
                .param("sortedBy", "name"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Carlos"));
    }

}
