package com.example.graphqldemo.controller;

import com.example.graphqldemo.dto.StudentRequest;
import com.example.graphqldemo.dto.StudentResponse;
import com.example.graphqldemo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @QueryMapping
    public List<StudentResponse> getAllStudents() {
        return service.getAllStudents();
    }

    @QueryMapping
    public StudentResponse getStudentById(@Argument Long id) {
        return service.getStudentById(id);
    }

    @MutationMapping
    public StudentResponse createStudent(@Argument StudentRequest request) {
        return service.createStudent(request);
    }

    @MutationMapping
    public StudentResponse updateStudent(@Argument Long id, @Argument StudentRequest request) {
        return service.updateStudent(id, request);
    }

    @MutationMapping
    public boolean deleteStudent(@Argument Long id) {
        return service.deleteStudent(id);
    }
}
