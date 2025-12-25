package com.example.twitter.exceptions;

import org.springframework.http.HttpStatus;

public class PasswordNotMatchException extends TwitterException {
    public PasswordNotMatchException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
