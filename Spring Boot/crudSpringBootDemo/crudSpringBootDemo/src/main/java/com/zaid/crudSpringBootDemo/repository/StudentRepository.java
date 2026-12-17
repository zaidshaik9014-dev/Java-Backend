package com.zaid.crudSpringBootDemo.repository;

import org.springframework.stereotype.Component;

import com.zaid.crudSpringBootDemo.Entity.Student;

@Component
public class StudentRepository {

    public Student saveStudent(Student studentReq) {
        //save to BD.
        System.out.println("Inside Student Repository");
        System.out.println("Exiting Student Repository");

        Student s1 = new Student();
        s1.setName("Zaid");
        s1.setAge(19);
        s1.setEmail("zaid@gmail.com");
        s1.setRollNo(894);
        s1.setSub("Spring Framework");

        return s1;
    }
}
