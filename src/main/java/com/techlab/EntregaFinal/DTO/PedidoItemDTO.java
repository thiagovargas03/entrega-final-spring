package com.techlab.EntregaFinal.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record PedidoItemDTO(
        @NotNull Long productoId,
        @Min(value = 1) int cantidad
) {}
