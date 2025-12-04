package com.techlab.EntregaFinal.Repository;

import java.util.List;

import com.techlab.EntregaFinal.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Producto, Long> {

    Producto findProductoById(Long id);

    List<Producto> searchByNombre(String nombre);

    List<Producto> findByNombreContaining(String nombre);

    List<Producto> findByPrecioLessThanEqual(Double precio);

    List<Producto> findByNombreContainingAndPrecioLessThanEqual(String nombre, Double precio);
}