/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistema_ventas.prueba.Servicio;

/**
 *
 * @author Adonis
 */
import com.sistema_ventas.prueba.Modelo.*;
import com.sistema_ventas.prueba.Repositorio.*;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoServicio {
    private final ProductoRepositorio productoRepositorio;

    public ProductoServicio(ProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }
    
    
    public List<Producto> listarProducto(){
    
        List<Producto> p = productoRepositorio.findAll();       
        return p;
    }
  
    public Producto registrarProducto(Producto producto){
    
     if(producto.getStock()<0){
         throw new IllegalArgumentException("Stock ingresado no valido");
     }
     if(producto.getPrecio()<=0){
     throw new IllegalArgumentException("Precio ingresado no valido");
     }
     
    return productoRepositorio.save(producto);
    
    }
    
    public Producto buscarIdProducto(String codigo){
       
        return productoRepositorio.findById(codigo).orElseThrow(() -> new IllegalArgumentException("No existe Producto"));
    }
    
    public boolean eliminarProducto(String codigo){
    
        if(productoRepositorio.existsById(codigo)){
        productoRepositorio.deleteById(codigo);
        return true;
    }

    return false;
    }
    
    public Producto actualizarProducto(String codigo,int stock,double precio){
         
        Producto p=buscarIdProducto(codigo);
        if(stock<0){
         throw new IllegalArgumentException("Stock ingresado no valido");
     }
     if(precio<=0){
     throw new IllegalArgumentException("Precio ingresado no valido");
     }
        p.setPrecio(precio);
        p.setStock(stock);
        
        
       return  productoRepositorio.save(p);
        
        
    }
    
    public void descontarStock(int cantidad, String codigo){
        
        if(cantidad<=0){
            throw new IllegalArgumentException("cantidad ingresado no valido");
        }
        if(productoRepositorio.existsById(codigo)){
            
            Producto p = buscarIdProducto(codigo);
            if(p.getStock()<cantidad){
            throw new IllegalArgumentException("La cantidad Ingresada es mayor a nuestro stock, no se puede completar la venta");
            }else{
                
                int stock = p.getStock()-cantidad;
                p.setStock(stock);
                productoRepositorio.save(p);
                
            }
            
        }else{
            throw new IllegalArgumentException("El producto ingresado no se valido");
        }
    }
}
