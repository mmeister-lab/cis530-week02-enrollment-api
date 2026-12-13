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

/*Custom exception for student records that cannot be found.*/
public class StudentNotFoundException extends RuntimeException {

    /*Construct an exception message containing
     * the requested student ID.
     * Accepts the ID of the missing student record.*/
    public StudentNotFoundException(long id) {
        /*Passes the error message to the parent exception class.*/
        super("Student with id " + id + " not found");
    }
}
