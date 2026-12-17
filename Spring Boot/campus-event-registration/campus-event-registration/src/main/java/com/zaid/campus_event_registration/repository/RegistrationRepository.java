package com.zaid.campus_event_registration.repository;

import org.springframework.stereotype.Repository;

import com.zaid.campus_event_registration.entity.Student;

@Repository
public class RegistrationRepository {

    public Student save(Student student) {

        System.out.println("Student received by Repository");

        return student;
    }
}