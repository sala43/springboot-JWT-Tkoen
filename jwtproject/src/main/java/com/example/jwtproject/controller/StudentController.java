package com.example.jwtproject.controller;

import com.example.jwtproject.entity.Student;
import com.example.jwtproject.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    StudentService studentService;

    @GetMapping("/getAllStudent")
    public List<Student> getAllStudent(){
        return studentService.getAllStudent();
    }
    @GetMapping("/getStudentById/{id}")
    public Student getStudentById(@PathVariable long id){
        return studentService.getStudentById(id);
    }
    @PostMapping("/createStudent")
    public Student createStudent(@RequestBody Student std){
       return studentService.createStudent(std);
    }

}
