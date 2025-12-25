package com.example.twitter.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TwitterException.class)
    public ResponseEntity<TwitterErrorResponse> handleException(TwitterException twitterException){
        TwitterErrorResponse twitterErrorResponse = new TwitterErrorResponse();
        twitterErrorResponse.setStatus(twitterException.getHttpStatus().value());
        twitterErrorResponse.setMessage(twitterException.getMessage());
        twitterErrorResponse.setTimestamp(System.currentTimeMillis());
        twitterErrorResponse.setLocalDateTime(LocalDateTime.now());

        return new ResponseEntity<>(twitterErrorResponse, twitterException.getHttpStatus());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<TwitterErrorResponse> handleException(MethodArgumentTypeMismatchException exception){
        TwitterErrorResponse twitterErrorResponse = new TwitterErrorResponse();
        twitterErrorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
        twitterErrorResponse.setMessage(exception.getMessage());
        twitterErrorResponse.setTimestamp(System.currentTimeMillis());
        twitterErrorResponse.setLocalDateTime(LocalDateTime.now());

        return new ResponseEntity<>(twitterErrorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<TwitterErrorResponse> handleException(MethodArgumentNotValidException exception){
        TwitterErrorResponse twitterErrorResponse = new TwitterErrorResponse();
        twitterErrorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
        twitterErrorResponse.setMessage(exception.getMessage());
        twitterErrorResponse.setTimestamp(System.currentTimeMillis());
        twitterErrorResponse.setLocalDateTime(LocalDateTime.now());

        return new ResponseEntity<>(twitterErrorResponse, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<TwitterErrorResponse> handleException(Exception exception){
        TwitterErrorResponse twitterErrorResponse = new TwitterErrorResponse();
        twitterErrorResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        twitterErrorResponse.setMessage(exception.getMessage());
        twitterErrorResponse.setTimestamp(System.currentTimeMillis());
        twitterErrorResponse.setLocalDateTime(LocalDateTime.now());

        return new ResponseEntity<>(twitterErrorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
