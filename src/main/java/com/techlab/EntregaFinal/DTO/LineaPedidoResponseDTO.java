package com.techlab.EntregaFinal.DTO;

public record LineaPedidoResponseDTO(
        Long id,
        Long productoId,
        int cantidad,
        double subtotal
) {}
