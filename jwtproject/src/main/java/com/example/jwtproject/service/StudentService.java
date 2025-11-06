package com.example.jwtproject.service;

import com.example.jwtproject.entity.Student;

import java.util.List;

public interface StudentService {
    public List<Student> getAllStudent();
    public Student getStudentById(long id);
    public Student createStudent(Student std);
}
