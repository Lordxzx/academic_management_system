package com.alexandria.academic_management_system.exception.exceptions.NotValidException;

public class DuplicateResourceException extends NotValidException {

    private final String resourceName;

    public DuplicateResourceException(String resourceName) {

        super(String.format( "The %s is already registered", resourceName));
        this.resourceName = resourceName;
    }
}
