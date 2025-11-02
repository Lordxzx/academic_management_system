package com.alexandria.academic_management_system.exception.exceptions.not_found;

public class ResourceNotFounException extends NotFoundException {

    private final String ResourceName;
    private final String fieldName;
    private final Object fieldValue;

    public ResourceNotFounException(String resourceName, String fieldName, Object fieldValue) {

        super(String.format("%s not found with %s: %s", resourceName, fieldName, fieldValue));
        this.ResourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }
}
