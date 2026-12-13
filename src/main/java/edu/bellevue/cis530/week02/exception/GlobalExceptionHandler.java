/*
 * Bellevue University. (n.d.). Assignment 2.2 -
 * Student Enrollment REST API.
 * CIS 530 - Server-Side Development.
 *
 * Reference:
 * Ullenboom, C. (2025). Spring Boot 3 and Spring
 * Framework 6: The comprehensive guide to modern
 * Java development. Packt Publishing.
 *
 * Developed by M. Meister, 2026.
 */

package edu.bellevue.cis530.week02.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/*Provides centralized exception handling
 * for the REST controllers.*/
@RestControllerAdvice
public class GlobalExceptionHandler {

    /*Handles exceptions thrown when a requested
     * student record cannot be found.*/
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleStudentNotFound(
            StudentNotFoundException ex) {

        /*Create a map containing information
         * about the exception.*/
        Map<String, Object> response = new HashMap<>();

        /*Retrieve the message from the exception.*/
        response.put("message", ex.getMessage());

        /*Record the date and time of exception handling.*/
        response.put("timestamp", LocalDateTime.now());

        /*Include the numeric HTTP status code.*/
        response.put("status", HttpStatus.NOT_FOUND.value());

        /*Return an HTTP 404 Not Found response
         * containing the exception information.*/
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}