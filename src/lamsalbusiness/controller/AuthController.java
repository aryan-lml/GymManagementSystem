package lamsalbusiness.controller;

import lamsalbusiness.model.UserRole;

public class AuthController {

    public UserRole login(String username, String password) {
        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Username and password are required.");
        }

        username = username.trim();

        if (username.equals("admin") && password.equals("admin123")) {
            return UserRole.ADMIN;
        } else if (username.equals("member") && password.equals("member123")) {
            return UserRole.MEMBER;
        }

        throw new IllegalArgumentException("Invalid username or password.");
    }
}