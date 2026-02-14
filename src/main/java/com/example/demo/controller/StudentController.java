package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@RestController
@CrossOrigin("*")
public class StudentController {

@Autowired
StudentRepository repo;

@PostMapping("/addStudent")
public Student addStudent(@RequestBody Student student){

return repo.save(student);

}

@GetMapping("/getStudents")
public List<Student> getStudents(){

return repo.findAll();

}

}


