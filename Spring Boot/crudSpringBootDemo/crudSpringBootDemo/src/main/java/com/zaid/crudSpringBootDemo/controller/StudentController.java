package com.zaid.crudSpringBootDemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zaid.crudSpringBootDemo.Entity.Student;
import com.zaid.crudSpringBootDemo.Service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
        // ResponseEntity is used to customize the HTTP response.
        // It allows us to control the response body, HTTP status code, and headers.
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        /*
         * @RequestBody:
         * - Reads the data sent by the client in the HTTP request body.
         * - Usually receives data in JSON format.
         * - Converts the incoming JSON into the corresponding Java object.
         * - Spring uses Jackson (via HttpMessageConverter) for JSON conversion.
         *
         * jackson lib
         * Example:
         * JSON -> Student Java Object
         *
         * This allows us to access client data using Java getters and setters.
         */

        System.out.println("Inside Student Controller");
        Student createdStudent = studentService.createStudent(student);
        System.out.println("Exiting Student Controller");
        return ResponseEntity.status(201).body(createdStudent);

    }
}
