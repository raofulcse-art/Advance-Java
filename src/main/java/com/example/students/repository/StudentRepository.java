
package com.example.students.repository;

import com.example.students.domain.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    private static List<Student> students = new ArrayList<>();

    static {
        students.add(new Student(1, "xyz", 3.5));
        students.add(new Student(2, "mno", 2.5));
        students.add(new Student(3, "def", 3.75));
    }

    public List<Student> getAll() {
        return students;
    }

    public Student getById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public void save(Student student) {
        students.add(student);
    }

    public void delete(int id) {
        Student student = getById(id);

        if (student != null) {
            students.remove(student);
        }
    }

    public int count() {
        return students.size();
    }
    public String hello(){
        return "Hello! this is a student";
    }
}
