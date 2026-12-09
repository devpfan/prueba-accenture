package com.devpfan.franchise.domain.model;

/**
 * Modelo de dominio que representa una franquicia.
 *
 * @param id identificador único de la franquicia
 * @param name nombre de la franquicia
 */
public record Franchise(Long id, String name) {
}

