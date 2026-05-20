package org.dto;

import org.models.Credito;

import java.time.LocalDate;

public class Filtro {
    private String nombre;
    private Credito.Tipo tipo;
    private LocalDate fechaDesde;
    private LocalDate fechaHasta;
    private double montoDesde;
    private double montoHasta;

    public Filtro(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Credito.Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Credito.Tipo tipo) {
        this.tipo = tipo;
    }

    public LocalDate getFechaDesde() {
        return fechaDesde;
    }

    public void setFechaDesde(LocalDate fechaDesde) {
        this.fechaDesde = fechaDesde;
    }

    public LocalDate getFechaHasta() {
        return fechaHasta;
    }

    public void setFechaHasta(LocalDate fechaHasta) {
        this.fechaHasta = fechaHasta;
    }

    public double getMontoDesde() {
        return montoDesde;
    }

    public void setMontoDesde(double montoDesde) {
        this.montoDesde = montoDesde;
    }

    public double getMontoHasta() {
        return montoHasta;
    }

    public void setMontoHasta(double montoHasta) {
        this.montoHasta = montoHasta;
    }
}
