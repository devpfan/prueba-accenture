package com.devpfan.franchise.domain.exception;

/**
 * Excepción lanzada cuando un recurso solicitado no existe en el sistema.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
