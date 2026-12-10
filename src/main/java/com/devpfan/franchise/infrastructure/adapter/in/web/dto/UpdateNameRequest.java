package com.devpfan.franchise.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateNameRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String name) {
}
