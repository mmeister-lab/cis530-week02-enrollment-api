package edu.bellevue.cis530.week02.repository;

import edu.bellevue.cis530.week02.model.Student;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/*The repository performs the data storage and retrieval operations.*/
@Repository
public class StudentRepository {

    /*In-memory storage of student records
     *A Map stores information using key-value pairs. In this application,
     * the key is the student ID, and the value is the corresponding
     * Student object.*/
    private final Map<Long, Student> students = new HashMap<>();
    /*Generate unique student record identifiers.*/
    private final AtomicLong idCounter = new AtomicLong(1);

    /*Retrieve all student records
     * The findAll() method retrieves all student records currently stored
     * in the map.
     * List<Student>	Specifies the return data type.*/
    public List<Student> findAll() {
        /*Creates a list containing the retrieved objects.*/
        return new ArrayList<>(students.values());
    }

    /*The findById() method retrieves a single student record
     * based on its ID. If the ID does not exist in the map,
     * the method returns null.*/
    public Student findById(long id) {
        return students.get(id);
    }

    /*Create and store a new student record.*/
    public Student save(Student student) {
        /*idCounter.getAndIncrement() retrieves the current ID and increments the counter.
         *student.setId() assigns the generated ID to the student.*/
        student.setId(idCounter.getAndIncrement());
        /*students.put() stores the student in the map using the assigned ID as the key.*/
        students.put(student.getId(), student);
        /*Returns the newly created student record.*/
        return student;
    }

    /*Update an existing student record.*/
    public Student update(long id, Student student) {
        /*Preserve the original student record identifier.*/
        student.setId(id);
        /*Replace the existing student object in the map
         *with the updated student object.*/
        students.put(id, student);
        /*Returns the updated student record.*/
        return student;
    }

    /*Remove a student record by ID.*/
    public void delete(long id) {
        /*The return type is void because this method
         *does not need to return the deleted record.
         *The service layer will verify that the record exists.
         */
        students.remove(id);
    }
}
