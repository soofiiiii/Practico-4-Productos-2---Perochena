package com.example.demo.Controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Producto;
import com.example.demo.Service.ProductoService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping("/getAll")
    public ResponseEntity<ArrayList<Producto>> getAll() {
        return productoService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return productoService.getById(id);
    }

    @PostMapping("/alta")
    public ResponseEntity<String> addProducto(@RequestBody Producto nuevo) {
        return productoService.addProducto(nuevo);
    }

    @PutMapping("/{id}/precio")
    public ResponseEntity<String> updatePrecio(@PathVariable Long id, @RequestBody double precio) {
        return productoService.updatePrecio(id, precio);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        return productoService.deleteById(id);
    }

    @GetMapping("/precio/menor")
    public ResponseEntity<ArrayList<Producto>> getByPrecioMenor(@RequestParam double valor) {
        return productoService.getByPrecioMenor(valor);
    }

    @GetMapping("/precio/mayor")
    public ResponseEntity<ArrayList<Producto>> getByPrecioMayor(@RequestParam double valor) {
        return productoService.getByPrecioMayor(valor);
    }

    @GetMapping("/sinStock")
    public ResponseEntity<ArrayList<Producto>> getSinStock() {
        return productoService.getSinStock();
    }

}
