package com.example.demo.Service;

import java.util.ArrayList;

import org.springframework.http.ResponseEntity;

import com.example.demo.Entity.Producto;

public interface ProductoService {
    ResponseEntity<ArrayList<Producto>> getAll();

    ResponseEntity<String> addProducto(Producto nuevo);

    ResponseEntity<?> getById(Long id);

    ResponseEntity<String> updatePrecio(Long id, double nuevoPrecio);

    ResponseEntity<String> deleteById(Long id);

    ResponseEntity<ArrayList<Producto>> getByPrecioMenor(double precio);

    ResponseEntity<ArrayList<Producto>> getByPrecioMayor(double precio);

    ResponseEntity<ArrayList<Producto>> getSinStock();

}
