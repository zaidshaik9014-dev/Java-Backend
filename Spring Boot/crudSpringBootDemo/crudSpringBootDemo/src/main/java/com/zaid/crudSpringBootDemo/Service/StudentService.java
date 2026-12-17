package com.zaid.crudSpringBootDemo.Service;

import org.springframework.stereotype.Service;

import com.zaid.crudSpringBootDemo.Entity.Student;
import com.zaid.crudSpringBootDemo.repository.StudentRepository;

@Service
public class StudentService {

    //1. End point listen(app/students POST)

    //2. Bussiness Logic

    //3. Interact with DB to store

    //4. Response back to client(Postman)

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq) {
        //bussiness logic
        //store to db
        System.out.println("Inside Student Service");
        Student studentResp = studentRepository.saveStudent(studentReq);
        System.out.println("Exiting Student Service");
        return studentResp;
    }
}
