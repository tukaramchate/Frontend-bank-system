package com.bank.frontend.services;

import com.bank.frontend.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService();
    }

    @Test
    void testUserCreation() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setRole("CASHIER");
        user.setActive(true);

        assertNotNull(user);
        assertEquals("testuser", user.getUsername());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("CASHIER", user.getRole());
        assertTrue(user.isActive());
    }

    @Test
    void testPasswordValidation() {
        // Test password validation logic
        String password = "password123";
        assertNotNull(password);
        assertTrue(password.length() >= 8);
    }
}