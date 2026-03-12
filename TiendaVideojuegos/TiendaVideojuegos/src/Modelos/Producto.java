/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

/**
 *
 * @author Santiago
 */
public class Producto {
    
    private int id_producto;
    private String titulo;
    private String plataforma;
    private String genero;
    private double precio_venta;
    private int stock;
    
public Producto() {
    }

  
public Producto(String titulo, String plataforma, String genero, double precio_venta, int stock) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.precio_venta = precio_venta;
        this.stock = stock;
    }

    // Constructor para leer 
public Producto(int id_producto, String titulo, String plataforma, String genero, double precio_venta, int stock) {
        this.id_producto = id_producto;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.precio_venta = precio_venta;
        this.stock = stock;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getPrecio_venta() {
        return precio_venta;
    }

    public void setPrecio_venta(double precio_venta) {
        this.precio_venta = precio_venta;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    
}

