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
package edu.bellevue.cis530.week02.service;

import edu.bellevue.cis530.week02.model.Student;
import edu.bellevue.cis530.week02.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.bellevue.cis530.week02.exception.StudentNotFoundException;

import java.util.List;


/*The @Service annotation identifies the class as a
 * Spring-managed service component.
 * The service layer establishes the business rules
 * governing student record operations.*/
@Service
public class StudentService {

    /*Reference to the repository responsible for
     * student record storage and retrieval.*/
    private final StudentRepository studentRepository;

    /*Constructor dependency injection allows Spring
     * to provide an instance of StudentRepository.*/
    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /*Retrieve all student records through the repository.*/
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    /*Create a new student record through the repository.*/
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    /*Retrieve a student record and verify that it exists.*/
    public Student findById(long id) {

        /*Retrieve the student record from the repository.*/
        Student student = studentRepository.findById(id);

        /*The repository returns null if the student record
         * does not exist. The service layer handles this
         * condition by throwing a custom exception.*/
        if (student == null) {
            throw new StudentNotFoundException(id);
        }

        /*Return the requested student record.*/
        return student;
    }

    /*Update an existing student record.*/
    public Student update(long id, Student student) {

        /*Verify that the student record exists before
         * attempting to update it. The update operation will
         * not proceed if the student record does not exist.*/
        findById(id);

        /*Pass the student ID and updated student object
         * to the repository and return the updated record.*/
        return studentRepository.update(id, student);
    }

    /*Delete an existing student record.*/
    public void delete(long id) {

        /*Verify that the student record exists before
         * attempting to delete it. The deletion operation will
         * not proceed if the student record does not exist.*/
        findById(id);

        /*Instruct the repository to remove the student
         * record associated with the specified ID.*/
        studentRepository.delete(id);
    }
}
