package com.example;

public class AuthService {
    public boolean login(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        if (username.equals("admin") && password.equals("12345")) {
            System.out.println("Login successful for admin");
            return true;
        }
        return false;
    }

    public String getRole(String username) {
        if ("admin".equals(username)) {
            return "ADMIN";
        }
        return "USER";
    }
}
