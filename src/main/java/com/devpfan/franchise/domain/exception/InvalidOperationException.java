package com.devpfan.franchise.domain.exception;

/**
 * Excepción lanzada cuando una operación incumple reglas de negocio o invariantes de dominio.
 */
public class InvalidOperationException extends RuntimeException {

    public InvalidOperationException(String message) {
        super(message);
    }
}
