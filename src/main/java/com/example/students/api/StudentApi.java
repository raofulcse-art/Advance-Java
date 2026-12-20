
package com.example.students.api;

import com.example.students.domain.Student;
import com.example.students.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentApi {

    private final StudentService studentService;

    public StudentApi(StudentService studentService) {
        this.studentService = studentService;
    }

    // Get all students
    @GetMapping
    public List<Student> getAll() {
        return studentService.getAll();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Student getById(@PathVariable int id) {
        return studentService.getById(id);
    }

    // Add a new student
    @PostMapping
    public void save(@RequestBody Student student) {
        studentService.save(student);
    }

    // Update an existing student
    @PutMapping("/{id}")


    // Delete a student
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        studentService.delete(id);
    }

    // Get total student count
    @GetMapping("/count")
    public int count() {
        return studentService.count();
    }
    @GetMapping("/hello")
    public String hello(){
        return studentService.hello();
    }
}
