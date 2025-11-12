package com.example.demo.Service;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Producto;
import com.example.demo.Repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public ResponseEntity<ArrayList<Producto>> getAll() {
        ArrayList<Producto> productos = new ArrayList<>(productoRepository.findAll());
        return ResponseEntity.ok(productos);
    }

    @Override
    public ResponseEntity<String> addProducto(Producto nuevo) {
        productoRepository.save(nuevo);
        return ResponseEntity.ok("Producto agregado correctamente: " + nuevo.getNombre());
    }

    @Override
    public ResponseEntity<?> getById(Long id) {
        Optional<Producto> encontrado = productoRepository.findById(id);
        return encontrado.<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).body("No se encontró producto con id: " + id));
    }

    @Override
    public ResponseEntity<String> updatePrecio(Long id, double nuevoPrecio) {
        Optional<Producto> encontrado = productoRepository.findById(id);
        if (encontrado.isPresent()) {
            Producto p = encontrado.get();
            p.setPrecio(nuevoPrecio);
            productoRepository.save(p);
            return ResponseEntity.ok("Precio actualizado correctamente.");
        }
        return ResponseEntity.status(404).body("Producto no encontrado.");
    }

    @Override
    public ResponseEntity<String> deleteById(Long id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return ResponseEntity.ok("Producto eliminado correctamente.");
        }
        return ResponseEntity.status(404).body("Producto no encontrado.");
    }

    @Override
    public ResponseEntity<ArrayList<Producto>> getByPrecioMenor(double precio) {
        ArrayList<Producto> lista = new ArrayList<>(productoRepository.findByPrecioLessThan(precio));
        return ResponseEntity.ok(lista);
    }

    @Override
    public ResponseEntity<ArrayList<Producto>> getByPrecioMayor(double precio) {
        ArrayList<Producto> lista = new ArrayList<>(productoRepository.findByPrecioGreaterThan(precio));
        return ResponseEntity.ok(lista);
    }

    @Override
    public ResponseEntity<ArrayList<Producto>> getSinStock() {
        ArrayList<Producto> lista = new ArrayList<>(productoRepository.findByStockEquals(0));
        return ResponseEntity.ok(lista);
    }

}