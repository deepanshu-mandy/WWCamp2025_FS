package com.example.demo2.service;

import com.example.demo2.model.Student;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentService {

    private final Map<Integer, Student> studentMap = new HashMap<>();

    public void addStudent(Student student) {
        studentMap.put(student.getId(), student);
    }

    public boolean existsById(int id) {
        return studentMap.containsKey(id);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(studentMap.values());
    }

    public Student getStudentById(int id) {
        return studentMap.get(id);
    }

    public boolean deleteStudent(int id) {
        return studentMap.remove(id) != null;
    }
}
