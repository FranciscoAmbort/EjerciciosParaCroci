package org.dto;

public class ResultadoMet4Dto {
    private String nombre;
    private double cantidadPrestada;
    private double cantidadPagada;

    public ResultadoMet4Dto(String nombre, double cantidadPrestada, double cantidadPagada) {
        this.nombre = nombre;
        this.cantidadPrestada = cantidadPrestada;
        this.cantidadPagada = cantidadPagada;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCantidadPrestada() {
        return cantidadPrestada;
    }

    public void setCantidadPrestada(double cantidadPrestada) {
        this.cantidadPrestada = cantidadPrestada;
    }

    public double getCantidadPagada() {
        return cantidadPagada;
    }

    public void setCantidadPagada(double cantidadPagada) {
        this.cantidadPagada = cantidadPagada;
    }
}
