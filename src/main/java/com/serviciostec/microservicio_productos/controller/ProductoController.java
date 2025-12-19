package com.serviciostec.microservicio_productos.controller;

import com.serviciostec.microservicio_productos.entity.Producto;
import com.serviciostec.microservicio_productos.repository.ProductoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.annotation.PostConstruct;

import java.util.List;
import java.util.Arrays;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoRepository repository;

    public ProductoController(ProductoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Producto> obtenerProductos() {
        return repository.findAll();
    }

    @PostConstruct
    public void cargarDatos() {
        if (repository.count() == 0) {
            repository.saveAll(Arrays.asList(
                    new Producto("Aceite Sintético 5W30 (Desde Server)", 35000, "Aceites", ""),
                    new Producto("Filtro de Aire (Desde Server)", 12000, "Filtros", ""),
                    new Producto("Batería 55Ah (Desde Server)", 65000, "Baterías", ""),
                    new Producto("Líquido de Frenos (Desde Server)", 8000, "Líquidos", "")
            ));
            System.out.println("--- DATOS DE PRUEBA CARGADOS ---");
        }
    }
}