package com.zaid.campus_event_registration.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zaid.campus_event_registration.entity.Student;
import com.zaid.campus_event_registration.service.RegistrationService;

@RestController
@RequestMapping("/api/students")
public class RegistrationController {

    private final RegistrationService registrationService;

    // Constructor Injection
    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    public Student registerStudent(@RequestBody Student student) {

        return registrationService.registerStudent(student);
    }
}