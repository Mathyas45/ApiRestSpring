package com.mathyas.apirest.exceptions;

/**
 * Excepción para cuando no se encuentra un recurso (404)
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

