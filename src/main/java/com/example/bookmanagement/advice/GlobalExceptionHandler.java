package com.example.bookmanagement.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.bookmanagement.exception.BookNotFoundException;
import com.example.bookmanagement.exception.InvalidBookException;

public class GlobalExceptionHandler {
    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<String> handleBookNotFoundException(BookNotFoundException ex) {
        return new ResponseEntity<>(
            ex.getMessage(),
            HttpStatus.NOT_FOUND
        );
    }


}
