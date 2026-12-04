/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistema_ventas.prueba.Controller;

/**
 *
 * @author Adonis
 */
import com.sistema_ventas.prueba.Repositorio.ProductoRepositorio;
import com.sistema_ventas.prueba.Servicio.ProductoServicio;
import com.sistema_ventas.prueba.Modelo.Producto;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    
    private final ProductoServicio productoServicio;

    public ProductoController(ProductoServicio productoServicio) {
        this.productoServicio = productoServicio;
    }
    
    @GetMapping
    public List<Producto> listarProducto(){
        return productoServicio.listarProducto();
    }
    
    
    @GetMapping("/{codigo}")
    public Producto buscarProductoId(@PathVariable("codigo") String codigo){
        return productoServicio.buscarIdProducto(codigo);
    }
    
    @PostMapping("/registrarProducto")
    public void registrarProducto(@RequestBody Producto producto){
        productoServicio.registrarProducto(producto);
    }
}
