package org.dto;

import org.models.Contrato;

import java.time.LocalDate;

public class Filtro {
    private String nombre;
    private Contrato.Tipo tipo;
    private LocalDate fechaI;
    private LocalDate fechaF;
    private double tarifaDesde;
    private double tarifaHasta;

    public Filtro(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Contrato.Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Contrato.Tipo tipo) {
        this.tipo = tipo;
    }

    public LocalDate getFechaI() {
        return fechaI;
    }

    public void setFechaI(LocalDate fechaI) {
        this.fechaI = fechaI;
    }

    public LocalDate getFechaF() {
        return fechaF;
    }

    public void setFechaF(LocalDate fechaF) {
        this.fechaF = fechaF;
    }

    public double getTarifaDesde() {
        return tarifaDesde;
    }

    public void setTarifaDesde(double tarifaDesde) {
        this.tarifaDesde = tarifaDesde;
    }

    public double getTarifaHasta() {
        return tarifaHasta;
    }

    public void setTarifaHasta(double tarifaHasta) {
        this.tarifaHasta = tarifaHasta;
    }
}
