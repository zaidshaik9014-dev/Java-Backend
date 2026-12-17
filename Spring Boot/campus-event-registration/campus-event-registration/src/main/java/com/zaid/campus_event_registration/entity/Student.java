package com.zaid.campus_event_registration.entity;

public class Student {

    private String name;
    private String email;
    private String rollNumber;
    private String eventName;

    public Student() {
    }

    public Student(String name, String email, String rollNumber, String eventName) {
        this.name = name;
        this.email = email;
        this.rollNumber = rollNumber;
        this.eventName = eventName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }
}