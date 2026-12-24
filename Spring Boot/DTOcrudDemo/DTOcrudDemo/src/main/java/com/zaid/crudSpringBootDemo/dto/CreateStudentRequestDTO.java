package com.zaid.crudSpringBootDemo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateStudentRequestDTO {
    @NotBlank(message = "Name cannot be null/empty/blank.")
    @Size(min = 2, max = 50, message = "Student name must be within 2 to 50 char long.")
    private String name;

    @NotNull(message = "Age is req.")
    @Min(value = 18, message = "Student must be atleat 18 years old.")
    private int age;

    @NotBlank(message = "Student email cannot be blank.")
    @Email(message = "Student email must be valid.")
    private String email;

    @NotNull(message = "Roll no is req.")
    private int rollNo;

    @NotBlank(message = "Subject is req.")
    private String sub;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSub() {
        return sub;
    }

    public void setSub(String sub) {
        this.sub = sub;
    }
}
