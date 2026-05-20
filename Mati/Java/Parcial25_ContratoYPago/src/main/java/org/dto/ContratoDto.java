package org.dto;

import org.models.Contrato;

import java.time.LocalDate;

public class ContratoDto {
    private long idContrato;
    private String nombre;
    private Contrato.Tipo tipo;
    private double Tarifa;
    private LocalDate fechaI;
    private LocalDate fechaF;
    private Contrato.Estado estado;

    public ContratoDto(long idContrato, String nombre, Contrato.Tipo tipo, double tarifa, LocalDate fechaI, LocalDate fechaF, Contrato.Estado estado) {
        this.idContrato = idContrato;
        this.nombre = nombre;
        this.tipo = tipo;
        Tarifa = tarifa;
        this.fechaI = fechaI;
        this.fechaF = fechaF;
        this.estado = estado;
    }

    public long getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(long idContrato) {
        this.idContrato = idContrato;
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
        return Tarifa;
    }

    public void setTarifa(double tarifa) {
        Tarifa = tarifa;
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
