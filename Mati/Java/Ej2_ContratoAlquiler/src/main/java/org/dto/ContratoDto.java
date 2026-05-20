package org.dto;

import org.models.Contrato;

import java.time.LocalDate;

public class ContratoDto {
    private long id;
    private String nombre;
    private Contrato.Tipo tipo;
    private double monto;
    private LocalDate fechaI;
    private LocalDate fechaF;
    private Contrato.Estado estado;

    public ContratoDto(Contrato c) {
        this.id = c.getId();
        this.nombre = c.getNombre();
        this.tipo = c.getTipo();
        this.monto = c.getMonto();
        this.fechaI = c.getFechaI();
        this.fechaF = c.getFechaF();
        this.estado = c.getEstado();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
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

    public Contrato.Estado getEstado() {
        return estado;
    }

    public void setEstado(Contrato.Estado estado) {
        this.estado = estado;
    }
}
