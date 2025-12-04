package com.techlab.EntregaFinal.DTO;

import java.util.List;

public record PedidoResponseDTO(
        Long id,
        double total,
        List<LineaPedidoResponseDTO> productos
) {}
