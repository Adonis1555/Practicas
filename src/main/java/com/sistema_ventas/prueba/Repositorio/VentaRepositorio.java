/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.sistema_ventas.prueba.Repositorio;

/**
 *
 * @author Adonis
 */
import com.sistema_ventas.prueba.Modelo.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
public interface VentaRepositorio extends JpaRepository<Venta,Long>{
    
}
