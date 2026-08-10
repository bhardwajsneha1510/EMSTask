package com.tekpyramid.exception;

public class AuthenticationFailedException
        extends EMSException {

    public AuthenticationFailedException() {
        super("Invalid username or password. Please try again.");
    }
}
