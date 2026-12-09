package com.devpfan.franchise.domain.model;

/**
 * Modelo de dominio que representa una sucursal perteneciente a una franquicia.
 *
 * @param id identificador único de la sucursal
 * @param name nombre de la sucursal
 * @param franchiseId identificador de la franquicia asociada
 */
public record Branch(Long id, String name, Long franchiseId) {
}

