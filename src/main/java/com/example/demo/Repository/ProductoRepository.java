package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.Entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Productos con precio menor a un valor dado
    List<Producto> findByPrecioLessThan(double precio);

    // Productos con precio mayor a un valor dado
    List<Producto> findByPrecioGreaterThan(double precio);

    // Productos sin stock
    List<Producto> findByStockEquals(int stock);
}

