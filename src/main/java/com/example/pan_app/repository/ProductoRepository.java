package com.example.pan_app.repository;

import com.example.pan_app.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // ¡No necesitamos escribir métodos!
    // Spring Data JPA ya nos da:
    // - save(), findAll(), findById(), deleteById(), etc.
}