package com.tekpyramid.service.impl;

import com.tekpyramid.exception.AuthenticationFailedException;
import com.tekpyramid.exception.LoginAttemptsExceededException;
import com.tekpyramid.model.User;
import com.tekpyramid.service.AuthenticationService;

public class AuthenticationServiceImpl
        implements AuthenticationService {

    private static final int MAX_LOGIN_ATTEMPTS = 3;

    private final User defaultUser;

    // Track failed login attempts
    private int failedAttempts;

    public AuthenticationServiceImpl() {

        defaultUser =
                new User(
                        "admin",
                        "admin123"
                );

        failedAttempts = 0;
    }

    @Override
    public boolean authenticate(
            String username,
            String password) {

        // Check if maximum attempts already reached
        if (failedAttempts >= MAX_LOGIN_ATTEMPTS) {
            throw new LoginAttemptsExceededException();
        }

        // Validate null values
        if (username == null || password == null) {
            failedAttempts++;
            throw new AuthenticationFailedException();
        }

        boolean authenticated =
                defaultUser
                        .getUsername()
                        .equals(username)

                        && defaultUser
                        .matchesPassword(password);

        if (authenticated) {
            // Reset attempts after successful login
            failedAttempts = 0;
            return true;
        }

        // Increase failed attempt count
        failedAttempts++;

        throw new AuthenticationFailedException();
    }

    @Override
    public int getMaxLoginAttempts() {
        return MAX_LOGIN_ATTEMPTS;
    }
}