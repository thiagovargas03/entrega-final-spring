package com.techlab.EntregaFinal.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private double precio;
    private int stock;
    private String descripcion;
    private String categoria;
    private String imgUrl;

    // metodo constructor
    public Producto(String nombre, double precio,int stock, String descripcion, String categoria, String imgUrl) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.imgUrl = imgUrl;
    }

    public Producto() {
    }
}