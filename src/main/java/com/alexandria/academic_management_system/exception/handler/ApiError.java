package com.alexandria.academic_management_system.exception.handler;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@Getter
public class ApiError {

    private int status;
    private String error;
    private String message;
    private LocalDateTime timestamp;
}
