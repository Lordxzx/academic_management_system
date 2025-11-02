package com.alexandria.academic_management_system.service;

import com.alexandria.academic_management_system.model.dtos.studentDTO.StudentRequestDTO;
import com.alexandria.academic_management_system.model.dtos.studentDTO.StudentResponseDTO;

import java.util.List;

public interface IStudentService {

    StudentResponseDTO createStudent (StudentRequestDTO dto);

    StudentResponseDTO getStudentById (Long id);

    List<StudentResponseDTO> listAllStudent();

    StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto);

    void deleteStudent(Long id);

}
