package com.alexandria.academic_management_system.service;

import com.alexandria.academic_management_system.exception.exceptions.NotValidException.DuplicateResourceException;
import com.alexandria.academic_management_system.exception.exceptions.NotValidException.NotValidException;
import com.alexandria.academic_management_system.model.dtos.studentDTO.StudentRequestDTO;
import com.alexandria.academic_management_system.model.dtos.studentDTO.StudentResponseDTO;
import com.alexandria.academic_management_system.model.entities.Student;
import com.alexandria.academic_management_system.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.HashSet;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock private StudentRepository studentRepository;

    @InjectMocks private StudentServiceImpl studentService;

    @Test
    void createStudent_whenEmailExists_shouldThrowDuplicateResourceException() {

        // Arrange
        StudentRequestDTO dto = new StudentRequestDTO(
                "Habib",
                "Pinto",
                "example@local.com",
                LocalDate.of(2025,10,10));
        when(studentRepository.existsByEmail("example@local.com")).thenReturn(true);

        // Act & assert
        assertThrows(DuplicateResourceException.class, () -> studentService.createStudent(dto));

        // Verify that save() was never called
        verify(studentRepository, never()).save(any());

    }

    @Test
    void createStudent_whenValidData_shouldSaveAndReturn() {

        // Arrange
        StudentRequestDTO dto = new StudentRequestDTO(
                "Habib",
                "Pinto",
                "example@local.com",
                LocalDate.of(2025,10,10));

        Student savedEntity = new Student(
                1L,
                "Habib",
                "Pinto",
                "example@local.com",
                LocalDate.of(2025, 10, 10),
                true,
                new HashSet<>()
        );

        when(studentRepository.existsByEmail(anyString())).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenReturn(savedEntity);

        // Act
        StudentResponseDTO response = studentService.createStudent(dto);

        // Assert
        assertThat(response).isNotNull();
        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getName()).isEqualTo("Habib");
        assertThat(response.getLastName()).isEqualTo("Pinto");
        assertThat(response.getEmail()).isEqualTo("example@local.com");

        // Verify that save() was called exactly once
        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void createStudent_whenInvalidData_shouldThrowInvalidDAtaException() {

        //Arrange
        StudentRequestDTO dto = new StudentRequestDTO(
                "Habib",
                "Pinto",
                null,
                LocalDate.of(2025,10,10));

        assertThrows(NotValidException.class, () -> studentService.createStudent(dto));

        verify(studentRepository, never()).save(any());
    }
}
