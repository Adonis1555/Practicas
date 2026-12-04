package com.sistema_ventas.prueba.Modelo;
import jakarta.persistence.*;


@Entity
@Table(name="producto")
public class Producto{

    @Id
    private String codigo;

    @Column(nullable=false, length=20)
    private String producto;
    
    @Column(nullable=false)
    private int stock;
    
    @Column(nullable=false)
    private double precio;

    public Producto() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    
    
}