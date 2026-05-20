package org.dto;

import org.models.Contrato;

import java.time.LocalDate;

public class ContratoDto {
    private long id;
    private String nombre;
    private Contrato.Tipo tipo;
    private double tarifa;
    private LocalDate fechaI;
    private LocalDate fechaF;
    private Contrato.Estado estado;

    public ContratoDto(long id, String nombre, Contrato.Tipo tipo, double tarifa, LocalDate fechaI, LocalDate fechaF, Contrato.Estado estado) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.tarifa = tarifa;
        this.fechaI = fechaI;
        this.fechaF = fechaF;
        this.estado = estado;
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

    public double getTarifa() {
        return tarifa;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;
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
