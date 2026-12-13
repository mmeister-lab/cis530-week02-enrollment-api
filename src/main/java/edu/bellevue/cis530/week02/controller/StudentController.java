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

package edu.bellevue.cis530.week02.controller;

import edu.bellevue.cis530.week02.model.Student;
import edu.bellevue.cis530.week02.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/*The controller layer receives HTTP requests,
 * communicates with the service layer, and
 * constructs HTTP responses.*/
@RestController
@RequestMapping("/api/students")
public class StudentController {

    /*Reference to the service responsible for
     * student record business logic.*/
    private final StudentService studentService;

    /*Constructor dependency injection allows Spring
     * to provide an instance of StudentService.*/
    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /*Retrieve all student records in response
     * to an HTTP GET request.*/
    @GetMapping
    public ResponseEntity<?> getAllStudents() {
        /*Retrieve student records through the service layer
         * and return an HTTP 200 OK response.
         * Operations performed by single statement:
            1. Calls the findAll() method in StudentService.
            2. The service calls the repository's findAll() method.
            3. The repository returns a list of student objects.
            4. ResponseEntity.ok() constructs an HTTP 200 OK response containing the list.
            5. Spring serializes the list into JSON for the HTTP response.*/
        return ResponseEntity.ok(studentService.findAll());
    }

    /*Retrieve an individual student record in response
     * to an HTTP GET request containing a student ID.*/
    @GetMapping("/{id}")
    /*@PathVariable	Extracts the student ID from the URL.*/
    public ResponseEntity<?> getStudentById(@PathVariable long id) {
        /*Retrieve the requested student record through
         * the service layer and return an HTTP 200 OK response.*/
        return ResponseEntity.ok(studentService.findById(id));
    }

    /*Create a new student record in response
     * to an HTTP POST request.
     * @RequestBody instructs Spring to deserialize
     * the JSON request body into a Student object.*/
    @PostMapping
    public ResponseEntity<?> saveStudent(@RequestBody Student student) {
        /*Pass the student object to the service layer
         * to create a new student record.*/
        Student createdStudent = studentService.save(student);

        /*Return an HTTP 201 Created response containing
         * the newly created student record.*/
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }


    /*Update an existing student record in response
     * to an HTTP PUT request.
     * @PathVariable identifies the student record to update.
     * @RequestBody provides the updated student information.*/
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable long id,
                                           @RequestBody Student student) {

        /*Pass the student ID and updated student object
         * to the service layer. The service layer verifies
         * that the student record exists before updating it.*/
        Student updatedStudent = studentService.update(id, student);

        /*Return an HTTP 200 OK response containing
         * the updated student record.*/
        return ResponseEntity.ok(updatedStudent);
    }

    /*Delete an existing student record in response
     * to an HTTP DELETE request.
     * @PathVariable extracts the student ID from the URL.*/
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable long id) {

        /*Pass the student ID to the service layer.
         * The service layer verifies that the student
         * record exists before deleting it.*/
        studentService.delete(id);

        /*Return an HTTP 204 No Content response
         * indicating successful deletion.
         * HTTP 204 rather than HTTP 200 because the deletion
         * does not need to return a student object.*/
        return ResponseEntity.noContent().build();
    }
}