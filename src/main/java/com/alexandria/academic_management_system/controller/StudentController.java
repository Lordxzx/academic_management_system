package com.alexandria.academic_management_system.controller;

import com.alexandria.academic_management_system.model.dtos.studentDTO.StudentRequestDTO;
import com.alexandria.academic_management_system.model.dtos.studentDTO.StudentResponseDTO;
import com.alexandria.academic_management_system.service.IStudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final IStudentService studentService;

@PostMapping
public ResponseEntity<StudentResponseDTO> register(@Valid @RequestBody StudentRequestDTO dto) {
    StudentResponseDTO saved = studentService.createStudent(dto);

    URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(saved.getId())
            .toUri();

    return ResponseEntity.created(location).body(saved);
}

@GetMapping("/{id}")
public ResponseEntity<StudentResponseDTO> getById(@PathVariable Long id) {
    StudentResponseDTO response = studentService.getStudentById(id);

    return ResponseEntity.ok(response);
}

@GetMapping
public ResponseEntity<List<StudentResponseDTO>> listAll() {
    List<StudentResponseDTO> list = studentService.listAllStudent();

    return ResponseEntity.ok(list);
}

@PutMapping("/{id}")
public ResponseEntity<StudentResponseDTO> update(@PathVariable Long id, @Valid @RequestBody StudentRequestDTO dto){

    StudentResponseDTO update = studentService.updateStudent(id, dto);

    return ResponseEntity.ok(update);
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable Long id) {
    studentService.deleteStudent(id);

    return ResponseEntity.noContent().build();
}

}
