package org.dto;

import org.models.Contrato;

import java.time.LocalDate;

public class FiltroContratoCompletado {
    private Contrato.Estado estado;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public FiltroContratoCompletado(LocalDate fechaInicio,LocalDate fechaF) {
        this.estado = Contrato.Estado.COMPLETED;
        this.fechaInicio = fechaInicio;
        this.fechaFin=fechaF;
    }

    public Contrato.Estado getEstado() {
        return estado;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }
}
