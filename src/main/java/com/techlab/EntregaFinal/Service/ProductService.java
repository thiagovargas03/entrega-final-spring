package com.techlab.EntregaFinal.Service;

import com.techlab.EntregaFinal.DTO.ProductDTO;
import com.techlab.EntregaFinal.DTO.ProductUpDTO;
import com.techlab.EntregaFinal.Exceptions.NotFoundException;
import com.techlab.EntregaFinal.Model.Producto;
import com.techlab.EntregaFinal.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo){
        this.repo = repo;
    }

    public List<Producto> obtenerTodos(){
        return repo.findAll();
    }

    public Producto obtenerPorId(Long id) {
        Producto producto = repo.findProductoById(id);

        if (producto == null) {
            throw new NotFoundException("Producto con id " + id + " no encontrado");
        }

        return producto;
    }

    public Producto crearProducto(ProductDTO dto){
        Producto p = new Producto();
        p.setNombre(dto.nombre());
        p.setPrecio(dto.precio());
        p.setStock(dto.stock());
        p.setDescripcion(dto.descripcion());
        p.setCategoria(dto.categoria());
        p.setImgUrl(dto.imgUrl());

        return repo.save(p);
    }

    public Producto actualizarProducto(Long id, ProductUpDTO dto) {

        Producto producto = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto con id " + id + " no encontrado"));

        // Actualizamos SOLO si el valor no es null
        if (dto.nombre() != null) producto.setNombre(dto.nombre());
        if (dto.precio() != producto.getPrecio()) producto.setPrecio(dto.precio());
        if (dto.stock() != producto.getStock()) producto.setStock(dto.stock());
        if (dto.descripcion() != null) producto.setDescripcion(dto.descripcion());
        if (dto.categoria() != null) producto.setCategoria(dto.categoria());
        if (dto.imgUrl() != null) producto.setImgUrl(dto.imgUrl());

        return repo.save(producto);
    }

    public void eliminarProducto(Long id) {
        Producto producto = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        repo.delete(producto);
    }


}
