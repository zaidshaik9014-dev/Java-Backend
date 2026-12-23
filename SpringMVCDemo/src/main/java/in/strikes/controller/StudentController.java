package in.strikes.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.strikes.entity.Student;
import in.strikes.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student studentReq) {
        Student studentRes = studentService.createStudent(studentReq);

        return ResponseEntity.ok(studentRes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        Student studentRes = studentService.getStudent(id);
        
        if (studentRes == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentRes);
    }
    
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudent() {
        List<Student> studentRes = studentService.getAllStudent();

        return ResponseEntity.ok(studentRes);
    }
}
