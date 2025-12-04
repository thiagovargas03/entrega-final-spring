package com.techlab.EntregaFinal.Controller;

import com.techlab.EntregaFinal.DTO.LineaPedidoResponseDTO;
import com.techlab.EntregaFinal.DTO.PedidoResponseDTO;
import com.techlab.EntregaFinal.DTO.UsuarioDTO;
import com.techlab.EntregaFinal.DTO.PedidoDTO;
import com.techlab.EntregaFinal.Model.Pedido;
import com.techlab.EntregaFinal.Model.Usuario;
import com.techlab.EntregaFinal.Service.PedidoService;
import com.techlab.EntregaFinal.Service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final PedidoService pedidoService;

    public UsuarioController(UsuarioService usuarioService, PedidoService pedidoService) {
        this.usuarioService = usuarioService;
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<Usuario> registrarUsuario(
            @Valid @RequestBody UsuarioDTO dto) {

        Usuario nuevo = usuarioService.registrarUsuario(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }


    @PostMapping("/{id}/pedidos")
    public ResponseEntity<PedidoResponseDTO> crearPedido(
            @PathVariable Long id,
            @Valid @RequestBody PedidoDTO dto) {

        Pedido pedido = pedidoService.crearPedido(id, dto);

        List<LineaPedidoResponseDTO> productos = pedido.getProductos().stream()
                .map(lp -> new LineaPedidoResponseDTO(
                        lp.getId(),
                        lp.getProducto().getId(),
                        lp.getCantidad(),
                        lp.getSubtotal()
                ))
                .toList();

        PedidoResponseDTO response = new PedidoResponseDTO(
                pedido.getId(),
                pedido.getTotal(),
                productos
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> obtenerTodos() {
        return ResponseEntity.ok(usuarioService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.obtenerPorId(id));
    }
}


