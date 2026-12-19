package com.zaid.crudSpringBootDemo.Service;

import java.util.List;
import java.util.Optional;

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

        studentReq.setDeleted(false);

        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    public Student getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);

        if (studentResp.isPresent()) {
            return studentResp.get();
        }

        return null;
    }

    public List<Student> getAllStudents() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();

        return studentList;
    }

    public Student updateStudent(Long id, Student studentReq) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if (existingStudent.isEmpty()) {
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSub(studentReq.getSub());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setDeleted(false);

        return studentRepository.save(studentToSave);
    }

    public boolean deleteStudent(Long id) {
        boolean isStudent = studentRepository.existsById(id);

        if (!isStudent) {
            return false;
        }

        studentRepository.deleteById(id);

        return true;
    }

    public boolean deleteStudentSoftly(Long id) {
        //1. get the record
        //2. delete = 1
        //3. save

        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if (existingStudent.isEmpty()) {
            return false;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setDeleted(true);

        studentRepository.save(studentToSave);

        return true;

    }
}
