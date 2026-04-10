package com.example.graphqldemo.controller;

import com.example.graphqldemo.dto.StudentRequest;
import com.example.graphqldemo.dto.StudentResponse;
import com.example.graphqldemo.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private StudentService service;

    @InjectMocks
    private StudentController controller;

    private StudentRequest request;
    private StudentResponse response;

    @BeforeEach
    void setUp() {
        request = new StudentRequest();
        request.setName("Alice");
        request.setCourse("Java");
        response = new StudentResponse(1L, "Alice", "Java");
    }

    @Test
    void getAllStudents_ShouldReturnList() {
        when(service.getAllStudents()).thenReturn(List.of(response));

        List<StudentResponse> result = controller.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("Alice", result.get(0).getName());
        verify(service, times(1)).getAllStudents();
    }

    @Test
    void getStudentById_ShouldReturnStudent() {
        when(service.getStudentById(1L)).thenReturn(response);

        StudentResponse result = controller.getStudentById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Alice", result.getName());
        verify(service, times(1)).getStudentById(1L);
    }

    @Test
    void createStudent_ShouldReturnCreatedStudent() {
        when(service.createStudent(request)).thenReturn(response);

        StudentResponse result = controller.createStudent(request);

        assertEquals("Alice", result.getName());
        assertEquals("Java", result.getCourse());
        verify(service, times(1)).createStudent(request);
    }

    @Test
    void updateStudent_ShouldReturnUpdatedStudent() {
        StudentRequest updateRequest = new StudentRequest();
        updateRequest.setName("Alice Updated");
        updateRequest.setCourse("Spring Boot");

        StudentResponse updatedResponse = new StudentResponse(1L, "Alice Updated", "Spring Boot");
        when(service.updateStudent(1L, updateRequest)).thenReturn(updatedResponse);

        StudentResponse result = controller.updateStudent(1L, updateRequest);

        assertEquals("Alice Updated", result.getName());
        assertEquals("Spring Boot", result.getCourse());
        verify(service, times(1)).updateStudent(1L, updateRequest);
    }

    @Test
    void deleteStudent_ShouldReturnTrue() {
        when(service.deleteStudent(1L)).thenReturn(true);

        boolean result = controller.deleteStudent(1L);

        assertTrue(result);
        verify(service, times(1)).deleteStudent(1L);
    }
}
