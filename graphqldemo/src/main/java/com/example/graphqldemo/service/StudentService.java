package com.example.graphqldemo.service;

import com.example.graphqldemo.dto.StudentRequest;
import com.example.graphqldemo.dto.StudentResponse;
import com.example.graphqldemo.model.Student;
import com.example.graphqldemo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;

    public List<StudentResponse> getAllStudents() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public StudentResponse getStudentById(Long id) {
        return toResponse(findById(id));
    }

    public StudentResponse createStudent(StudentRequest request) {
        return toResponse(repository.save(new Student(null, request.getName(), request.getCourse())));
    }

    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = findById(id);
        if (request.getName() != null) student.setName(request.getName());
        if (request.getCourse() != null) student.setCourse(request.getCourse());
        return toResponse(repository.save(student));
    }

    public boolean deleteStudent(Long id) {
        repository.deleteById(id);
        return true;
    }

    private Student findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(student.getId(), student.getName(), student.getCourse());
    }
}
