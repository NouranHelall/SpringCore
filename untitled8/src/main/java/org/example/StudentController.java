package org.example;

public class StudentController {

    private final org.example.StudentService service;

    public StudentController(org.example.StudentService service) {
        System.out.println("StudentController DI");
        this.service = service;
    }

    public void createStudent(String name) {
        service.createStudent(name);
    }
}