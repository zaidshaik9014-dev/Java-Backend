package com.zaid.crudSpringBootDemo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zaid.crudSpringBootDemo.Service.StudentService;
import com.zaid.crudSpringBootDemo.dto.CreateStudentRequestDTO;
import com.zaid.crudSpringBootDemo.dto.CreateStudentResponseDTO;
import com.zaid.crudSpringBootDemo.dto.UpdateStudentRequestDto;
import com.zaid.crudSpringBootDemo.dto.UpdateStudentResponseDto;

import jakarta.validation.Valid;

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

    public ResponseEntity<CreateStudentResponseDTO> createStudent(@Valid @RequestBody CreateStudentRequestDTO studentRequestDTO) {

        CreateStudentResponseDTO createdStudent = studentService.createStudent(studentRequestDTO);
        return ResponseEntity.status(201).body(createdStudent);
    }

    //read one student
    @GetMapping("/get/{id}")
    public ResponseEntity<CreateStudentResponseDTO> getStudent(@PathVariable Long id) {
        CreateStudentResponseDTO studentResp = studentService.getStudent(id);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);

        //or we can write this below one too
        //return ResponseEntity.status(HttpStatus.OK).body(studentResp);
    }

    //read or get all students
    @GetMapping("/getAll")
    public ResponseEntity<List<CreateStudentResponseDTO>> getAllStudent() {
        List<CreateStudentResponseDTO> studentList = studentService.getAllStudents();

        if (studentList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentList);

        //or we can write this below one too
        //return ResponseEntity.status(HttpStatus.OK).body(studentResp);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@PathVariable Long id, @RequestBody UpdateStudentRequestDto studentReq) {
        UpdateStudentResponseDto studentResp = studentService.updateStudent(id, studentReq);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(@RequestParam Long id) {
        boolean isDeleted = studentService.deleteStudent(id);

        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body("Record Deleted!");
    }

    @PatchMapping("/delete-soft")
    public ResponseEntity<String> deleteStudentSoftly(@RequestParam Long id) {
        boolean isDeleted = studentService.deleteStudentSoftly(id);

        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body("Record Deleted");
    }

}
