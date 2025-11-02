package com.alexandria.academic_management_system.exception.exceptions.not_found;

import com.alexandria.academic_management_system.exception.exceptions.base.AplicationException;

public class NotFoundException extends AplicationException {
    public NotFoundException(String message) {
        super(message);
    }
}
