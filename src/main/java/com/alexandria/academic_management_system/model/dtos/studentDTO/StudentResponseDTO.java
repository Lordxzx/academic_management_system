package com.alexandria.academic_management_system.model.dtos.studentDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentResponseDTO {

    private Long id;
    private String name;
    private String lastName;
    private String email;
    private LocalDate birthDate;
    private Boolean active;
}
