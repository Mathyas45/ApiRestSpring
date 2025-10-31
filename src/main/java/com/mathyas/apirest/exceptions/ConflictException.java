package com.mathyas.apirest.exceptions;

/**
 * Excepción para conflictos como duplicados (409)
 */
public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}

