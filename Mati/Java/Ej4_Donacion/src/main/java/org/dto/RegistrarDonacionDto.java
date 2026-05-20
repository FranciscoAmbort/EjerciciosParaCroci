package org.dto;

import org.models.Donacion;

import java.time.LocalDate;

public class RegistrarDonacionDto {
    private String nombre;
    private Donacion.Tipo tipo;
    private double monto;
    private LocalDate fecha;
    private String categoria;

    public RegistrarDonacionDto(String nombre, Donacion.Tipo tipo, double monto, LocalDate fecha, String categoria) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.monto = monto;
        this.fecha = fecha;
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Donacion.Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Donacion.Tipo tipo) {
        this.tipo = tipo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
