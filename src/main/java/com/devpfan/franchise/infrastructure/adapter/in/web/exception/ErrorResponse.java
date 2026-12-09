package com.devpfan.franchise.infrastructure.adapter.in.web.exception;

import java.time.Instant;
import java.util.List;

/**
 * Estructura estándar de respuesta para errores HTTP de la API.
 *
 * @param status código de estado HTTP
 * @param error descripción estándar del estado HTTP
 * @param message mensaje descriptivo del error
 * @param path ruta de la petición que originó el error
 * @param timestamp instante UTC en que ocurrió el error
 * @param details lista de detalles adicionales o errores de validación
 */
public record ErrorResponse(
        int status,
        String error,
        String message,
        String path,
        Instant timestamp,
        List<String> details) {
}
