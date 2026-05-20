package org.dto;

import java.time.LocalDate;

public class ProductoDto {
    private long id;
    private String nombreProducto;
    private String nombreCategoria;
    private double precio;
    private int stock;
    private LocalDate fecha;
    public ProductoDto(){}
    public ProductoDto(long id, String nombreProducto, String nombreCategoria, double precio, int stock, LocalDate fecha) {
        this.id = id;
        this.nombreProducto = nombreProducto;
        this.nombreCategoria = nombreCategoria;
        this.precio = precio;
        this.stock = stock;
        this.fecha = fecha;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
