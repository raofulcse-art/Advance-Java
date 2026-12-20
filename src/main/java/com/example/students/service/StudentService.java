
package com.example.students.service;

import com.example.students.domain.Student;
import com.example.students.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAll() {
        return studentRepository.getAll();
    }

    public Student getById(int id) {
        return studentRepository.getById(id);
    }

    public void save(Student student) {
        studentRepository.save(student);
    }


    public void delete(int id) {
        studentRepository.delete(id);
    }

    public int count() {
        return studentRepository.count();
    }
    public String hello(){
        return studentRepository.hello();
    }
}
