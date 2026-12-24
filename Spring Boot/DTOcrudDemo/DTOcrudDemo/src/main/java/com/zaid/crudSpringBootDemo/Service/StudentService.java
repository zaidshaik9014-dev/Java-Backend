package com.zaid.crudSpringBootDemo.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.zaid.crudSpringBootDemo.Entity.Student;
import com.zaid.crudSpringBootDemo.dto.CreateStudentRequestDTO;
import com.zaid.crudSpringBootDemo.dto.CreateStudentResponseDTO;
import com.zaid.crudSpringBootDemo.dto.UpdateStudentRequestDto;
import com.zaid.crudSpringBootDemo.dto.UpdateStudentResponseDto;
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

        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());


        Student studentRes = studentRepository.save(student);

        return mapToDto(studentRes);
    }

    public CreateStudentResponseDTO getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findById(id);

        if (studentResp.isPresent()) {
            return mapToDto(studentResp.get());
        }

        return null;
    }

    public List<CreateStudentResponseDTO> getAllStudents() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();

        return studentList.stream().map(this::mapToDto).toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto studentReq) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if (existingStudent.isEmpty()) {
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSub(studentReq.getSub());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setDeleted(false);
        studentToSave.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(studentToSave);

        return mapToUpdateDto(savedStudent);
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

    private Student mapToEntity(CreateStudentRequestDTO studentRequestDTO) {
        Student student = new Student();
        student.setName(studentRequestDTO.getName());
        student.setRollNo(studentRequestDTO.getRollNo());
        student.setSub(studentRequestDTO.getSub());
        student.setEmail(studentRequestDTO.getEmail());
        student.setAge(studentRequestDTO.getAge());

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
}
