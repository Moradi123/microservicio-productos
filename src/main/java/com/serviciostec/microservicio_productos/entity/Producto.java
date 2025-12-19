package com.serviciostec.microservicio_productos.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
@Data
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Integer precio;
    private String categoria;
    private String imagenUrl;

    public Producto() {}

    public Producto(String nombre, Integer precio, String categoria, String imagenUrl) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.imagenUrl = imagenUrl;
    }
}