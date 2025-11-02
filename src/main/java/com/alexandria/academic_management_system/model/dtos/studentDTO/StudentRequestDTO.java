package com.alexandria.academic_management_system.model.dtos.studentDTO;

import com.alexandria.academic_management_system.validation.annotation.UniqueEmail;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentRequestDTO {

    @NotBlank(message = "The name cannot by empty")
    @Size(max = 100, message = "The name cannot exceed 100 character")
    private String name;

    @NotBlank(message = "The lastname cannot by empty")
    @Size(max = 100, message = "The lastname cannot exceed 100 character")
    private String lastName;

    @Email(message = "Must be a valid email address")
    @NotBlank(message = "The email cannot by empty")
    @UniqueEmail
    private String email;

    @Past(message = "The date of birth must not exceed the current day")
    private LocalDate birthDate;
}
