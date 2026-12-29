package com.vinay.hospitalmanagement.exception;

public class PatientAlreadyExistsException extends RuntimeException {
    public PatientAlreadyExistsException(String s) {
        super(s);
    }
}
