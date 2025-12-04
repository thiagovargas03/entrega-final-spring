package com.techlab.EntregaFinal.Service;

import com.techlab.EntregaFinal.DTO.PedidoDTO;
import com.techlab.EntregaFinal.DTO.PedidoItemDTO;
import com.techlab.EntregaFinal.DTO.ProductDTO;
import com.techlab.EntregaFinal.DTO.ProductUpDTO;
import com.techlab.EntregaFinal.Exceptions.BadRequestException;
import com.techlab.EntregaFinal.Exceptions.NotFoundException;
import com.techlab.EntregaFinal.Model.LineaPedido;
import com.techlab.EntregaFinal.Model.Pedido;
import com.techlab.EntregaFinal.Model.Producto;
import com.techlab.EntregaFinal.Model.Usuario;
import com.techlab.EntregaFinal.Repository.PedidoRepository;
import com.techlab.EntregaFinal.Repository.ProductRepository;
import com.techlab.EntregaFinal.Repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final UsuarioRepository usuarioRepo;
    private final ProductRepository productoRepo;
    private final PedidoRepository pedidoRepo;

    public PedidoService(UsuarioRepository usuarioRepo, ProductRepository productoRepo, PedidoRepository pedidoRepo) {
        this.usuarioRepo = usuarioRepo;
        this.productoRepo = productoRepo;
        this.pedidoRepo = pedidoRepo;
    }

    @Transactional
    public Pedido crearPedido(Long usuarioId, PedidoDTO dto) {
        Usuario usuario = usuarioRepo.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);

        double total = 0;

        for (var item : dto.items()) {
            Producto producto = productoRepo.findById(item.productoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (producto.getStock() < item.cantidad()) {
                throw new RuntimeException(
                        "Stock insuficiente para el producto: " + producto.getNombre()
                );
            }

            producto.setStock(producto.getStock() - item.cantidad());
            productoRepo.save(producto);

            LineaPedido linea = new LineaPedido();
            linea.setPedido(pedido);
            linea.setProducto(producto);
            linea.setCantidad(item.cantidad());
            linea.setSubtotal(producto.getPrecio() * item.cantidad());

            pedido.getProductos().add(linea);
            total += linea.getSubtotal();
        }

        pedido.setTotal(total);
        return pedidoRepo.save(pedido);
    }
}


