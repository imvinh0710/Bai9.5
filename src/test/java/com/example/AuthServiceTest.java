package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {
    private final AuthService authService = new AuthService();

    @Test
    public void testLoginSuccess() {
        assertTrue(authService.login("admin", "12345"));
    }

    @Test
    public void testLoginFailure() {
        assertFalse(authService.login("user", "wrong"));
    }

    @Test
    public void testLoginNull() {
        assertFalse(authService.login(null, null));
    }

    @Test
    public void testGetRole() {
        assertEquals("ADMIN", authService.getRole("admin"));
        assertEquals("USER", authService.getRole("guest"));
    }
}
