package com.alexandria.academic_management_system.service;

import com.alexandria.academic_management_system.exception.exceptions.NotValidException.DuplicateResourceException;
import com.alexandria.academic_management_system.exception.exceptions.not_found.ResourceNotFounException;
import com.alexandria.academic_management_system.model.dtos.studentDTO.StudentRequestDTO;
import com.alexandria.academic_management_system.model.dtos.studentDTO.StudentResponseDTO;
import com.alexandria.academic_management_system.model.entities.Student;
import com.alexandria.academic_management_system.repository.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements IStudentService {

    private final StudentRepository studentRepository;

    @Override
    public StudentResponseDTO createStudent(StudentRequestDTO dto) {

        if(studentRepository.existsByEmail(dto.getEmail())){
            throw new DuplicateResourceException("Student");
        }

        Student student = Student.builder()
                .email(dto.getEmail())
                .name(dto.getName())
                .birthDate(dto.getBirthDate())
                .lastName(dto.getLastName())
                .active(true)
                .build();

        Student save = studentRepository.save(student);
        return mapToResponse(save);
    }

    @Override
    public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFounException("Student", "id", id));

        return mapToResponse(student);
    }

    @Override
    public List<StudentResponseDTO> listAllStudent() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFounException("Student", "id", id));

        student.setName(dto.getName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setBirthDate(dto.getBirthDate());

        Student updated = studentRepository.save(student);
        return mapToResponse(updated);
    }

    @Override
    public void deleteStudent(Long id) {
        if(!studentRepository.existsById(id)){
            throw new ResourceNotFounException("Student", "id", id);
        }
        studentRepository.deleteById(id);
    }

    private StudentResponseDTO mapToResponse(Student student) {
        return StudentResponseDTO.builder()
                .id(student.getId())
                .name(student.getName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                .birthDate(student.getBirthDate())
                .active(student.getActive())
                .build();
    }
}




