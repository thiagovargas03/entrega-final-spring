package com.techlab.EntregaFinal.Controller;

import com.techlab.EntregaFinal.DTO.ProductDTO;
import com.techlab.EntregaFinal.DTO.ProductUpDTO;
import com.techlab.EntregaFinal.Model.Producto;
import com.techlab.EntregaFinal.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }

    // GET PARA PRODUCTOS(CON ID O TODOS)
    @GetMapping("/products")
    public List<Producto> obtenerTodos(){
        return service.obtenerTodos();
    }

    @GetMapping("/products/{id}")
    public Producto obtenerPorId(@PathVariable Long id){
        return service.obtenerPorId(id);
    }

    // POST PARA PRODUCTOS
    @PostMapping("/products")
    public ResponseEntity<Producto> crearProducto(@Valid @RequestBody ProductDTO dto){
        Producto nuevo = service.crearProducto(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    //PUT PARA PRODUCTOS
    @PutMapping("/products/{id}")
    public Producto actualizarProducto(@PathVariable Long id,@Valid @RequestBody ProductUpDTO dto){
        return service.actualizarProducto(id,dto);
    }

    //DELETE PARA PRODUCTOS
    @DeleteMapping("products/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        service.eliminarProducto(id);
        return ResponseEntity.noContent().build(); // HTTP 204
    }


}
