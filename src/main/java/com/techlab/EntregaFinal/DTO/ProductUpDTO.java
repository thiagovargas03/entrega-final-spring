package com.techlab.EntregaFinal.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ProductUpDTO(
        String nombre,

        @Min(value = 0, message = "El precio no puede ser negativo")
        double precio,

        @Min(value = 0, message = "El stock no puede ser negativo")
        int stock,
        String descripcion,
        String categoria,
        String imgUrl) {
}
