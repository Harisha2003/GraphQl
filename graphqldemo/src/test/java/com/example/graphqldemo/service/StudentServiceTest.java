package com.example.graphqldemo.service;

import com.example.graphqldemo.dto.StudentRequest;
import com.example.graphqldemo.dto.StudentResponse;
import com.example.graphqldemo.model.Student;
import com.example.graphqldemo.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    private Student student;
    private StudentRequest request;
    private StudentResponse response;

    @BeforeEach
    void setUp() {
        student = new Student(1L, "Alice", "Java");
        request = new StudentRequest();
        request.setName("Alice");
        request.setCourse("Java");
        response = new StudentResponse(1L, "Alice", "Java");
    }

    @Test
    void getAllStudents_ShouldReturnList() {
        when(repository.findAll()).thenReturn(List.of(student));

        List<StudentResponse> result = service.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("Alice", result.get(0).getName());
        assertEquals("Java", result.get(0).getCourse());
        verify(repository, times(1)).findAll();
    }

    @Test
    void getStudentById_ShouldReturnStudent() {
        when(repository.findById(1L)).thenReturn(Optional.of(student));

        StudentResponse result = service.getStudentById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Alice", result.getName());
        assertEquals("Java", result.getCourse());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void getStudentById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> service.getStudentById(99L));

        assertEquals("Student not found with id: 99", exception.getMessage());
        verify(repository, times(1)).findById(99L);
    }

    @Test
    void createStudent_ShouldReturnCreatedStudent() {
        when(repository.save(any(Student.class))).thenReturn(student);

        StudentResponse result = service.createStudent(request);

        assertEquals("Alice", result.getName());
        assertEquals("Java", result.getCourse());
        verify(repository, times(1)).save(any(Student.class));
    }

    @Test
    void updateStudent_ShouldReturnUpdatedStudent() {
        StudentRequest updateRequest = new StudentRequest();
        updateRequest.setName("Alice Updated");
        updateRequest.setCourse("Spring Boot");

        Student updatedStudent = new Student(1L, "Alice Updated", "Spring Boot");

        when(repository.findById(1L)).thenReturn(Optional.of(student));
        when(repository.save(any(Student.class))).thenReturn(updatedStudent);

        StudentResponse result = service.updateStudent(1L, updateRequest);

        assertEquals("Alice Updated", result.getName());
        assertEquals("Spring Boot", result.getCourse());
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).save(any(Student.class));
    }

    @Test
    void deleteStudent_ShouldReturnTrue() {
        doNothing().when(repository).deleteById(1L);

        boolean result = service.deleteStudent(1L);

        assertTrue(result);
        verify(repository, times(1)).deleteById(1L);
    }
}
