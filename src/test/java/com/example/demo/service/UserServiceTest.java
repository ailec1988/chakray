package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserService userService;
    private UserRepository userRepository;

    @BeforeEach
    void setup() {

        userRepository = Mockito.mock(UserRepository.class);

        userService = new UserService(userRepository);
    }

    @Test
    void shouldCreateUser() {

        User user = new User();
        user.setEmail("test@mail.com");
        user.setName("Test");
        user.setPassword("password123");

        doNothing().when(userRepository).insert(any(User.class));

        User created = userService.createUser(user);

        assertNotNull(created);
        assertEquals("test@mail.com", created.getEmail());
    }

    @Test
    void shouldFindUserByTaxId() {

        User user = new User();
        user.setTaxId("ABC123456XYZ");

        when(userRepository.findByTaxId("ABC123456XYZ"))
                .thenReturn(Optional.of(user));

        Optional<User> result = userRepository.findByTaxId("ABC123456XYZ");

        assertTrue(result.isPresent());
    }

    @Test
    void shouldDeleteUser() {

        UUID id = UUID.randomUUID();

        when(userRepository.delete(id.toString())).thenReturn(true);

        userService.deleteUser(id.toString());

        verify(userRepository, times(1)).delete(id.toString());
    }
}
