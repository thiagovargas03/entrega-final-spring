package com.techlab.EntregaFinal.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record PedidoDTO(
        @NotNull List<PedidoItemDTO> items
) {}

