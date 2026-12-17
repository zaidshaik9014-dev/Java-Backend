package com.zaid.campus_event_registration.service;

import org.springframework.stereotype.Service;

import com.zaid.campus_event_registration.entity.Student;
import com.zaid.campus_event_registration.repository.RegistrationRepository;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;

    // Constructor Injection
    public RegistrationService(RegistrationRepository registrationRepository) {
        this.registrationRepository = registrationRepository;
    }

    public Student registerStudent(Student student) {

        System.out.println("Processing student registration");

        return registrationRepository.save(student);
    }
}