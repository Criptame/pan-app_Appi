package com.example.pan_app.controller;

import com.example.pan_app.entity.Producto;
import com.example.pan_app.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    
    @Autowired
    private ProductoRepository productoRepository;
    
    // 1. Obtener TODOS los productos
    @GetMapping
    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    }
    
    // 2. Obtener UN producto por ID
    @GetMapping("/{id}")
    public Producto getProductoById(@PathVariable Long id) {
        return productoRepository.findById(id).orElse(null);
    }
    
    // 3. Crear NUEVO producto
    @PostMapping
    public Producto createProducto(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }
    
    // 4. Actualizar producto existente
    @PutMapping("/{id}")
    public Producto updateProducto(@PathVariable Long id, @RequestBody Producto producto) {
        producto.setId(id); // Asegurar que usamos el ID correcto
        return productoRepository.save(producto);
    }
    
    // 5. Eliminar producto
    @DeleteMapping("/{id}")
    public String deleteProducto(@PathVariable Long id) {
        productoRepository.deleteById(id);
        return "Producto eliminado correctamente";
    }
}