package com.tekpyramid.exception;

public class LoginAttemptsExceededException extends RuntimeException {

    public LoginAttemptsExceededException() {
        super("Maximum login attempts exceeded. Access denied.");
    }
}
