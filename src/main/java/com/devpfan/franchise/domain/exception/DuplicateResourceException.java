package com.devpfan.franchise.domain.exception;

/**
 * Excepción lanzada cuando se intenta registrar un recurso duplicado.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
