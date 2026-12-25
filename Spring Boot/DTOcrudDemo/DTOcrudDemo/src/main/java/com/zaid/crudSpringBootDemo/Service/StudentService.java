package com.zaid.crudSpringBootDemo.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.zaid.crudSpringBootDemo.Entity.Student;
import com.zaid.crudSpringBootDemo.dto.CreateStudentRequestDTO;
import com.zaid.crudSpringBootDemo.dto.CreateStudentResponseDTO;
import com.zaid.crudSpringBootDemo.dto.UpdateStudentRequestDto;
import com.zaid.crudSpringBootDemo.dto.UpdateStudentResponseDto;
import com.zaid.crudSpringBootDemo.exception.DuplicateResourceException;
import com.zaid.crudSpringBootDemo.exception.ResourceNotFoundException;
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

    public CreateStudentResponseDTO createStudent(CreateStudentRequestDTO studentReqDto) {
        //bussiness logic
        //store to db

        Student student = mapToEntity(studentReqDto);

        if (emailExists(student)) {
            throw new DuplicateResourceException("Student with email " + student.getEmail() + " already exists.");
        }

        Student studentRes = studentRepository.save(student);

        return mapToDto(studentRes);
    }

    public CreateStudentResponseDTO getStudent(Long id) {
        Student studentResp = studentRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found"));

        return mapToDto(studentResp);
    }

    public List<CreateStudentResponseDTO> getAllStudents() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();

        return studentList.stream().map(this::mapToDto).toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto studentReq) {
        Student existingStudent = studentRepository
        .findByIdAndDeletedIsFalse(id)
        .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found"));

        existingStudent.setName(studentReq.getName());
        existingStudent.setRollNo(studentReq.getRollNo());
        existingStudent.setSub(studentReq.getSub());
        existingStudent.setAge(studentReq.getAge());
        existingStudent.setDeleted(false);
        existingStudent.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(existingStudent);

        return mapToUpdateDto(savedStudent);
    }

    public void deleteStudent(Long id) {
        Student studentToBeDeleted = studentRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found"));

        studentRepository.delete(studentToBeDeleted);
    }

    public void deleteStudentSoftly(Long id) {
        //1. get the record
        //2. delete = 1
        //3. save

        Student studentToBeDeleted = studentRepository
        .findByIdAndDeletedIsFalse(id)
        .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found"));

        studentToBeDeleted.setDeleted(true);

        studentRepository.save(studentToBeDeleted);

    }

    private Student mapToEntity(CreateStudentRequestDTO studentRequestDTO) {
        Student student = new Student();
        student.setName(studentRequestDTO.getName());
        student.setRollNo(studentRequestDTO.getRollNo());
        student.setSub(studentRequestDTO.getSub());
        student.setEmail(studentRequestDTO.getEmail());
        student.setAge(studentRequestDTO.getAge());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        student.setDeleted(false);

        return student;
    }

    private CreateStudentResponseDTO mapToDto(Student student) {
        CreateStudentResponseDTO responseDTO = new CreateStudentResponseDTO();

        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setSub(student.getSub());
        responseDTO.setMessage("Student created successfully");
        responseDTO.setCreatedAt(student.getCreatedAt());
        responseDTO.setUpdatedAt(student.getUpdatedAt());

        return responseDTO;
    }

    private UpdateStudentResponseDto mapToUpdateDto(Student student) {
        UpdateStudentResponseDto responseDTO = new UpdateStudentResponseDto();

        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setSub(student.getSub());
        responseDTO.setMessage("Student updated successfully");
        responseDTO.setUpdatedAt(student.getUpdatedAt());

        return responseDTO;
    }

    private boolean emailExists(Student student) {
        return studentRepository.existsByEmail(student.getEmail());
    }
}
