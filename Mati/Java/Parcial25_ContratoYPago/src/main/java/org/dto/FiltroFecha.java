package org.dto;

import org.models.Contrato;

import java.time.LocalDate;

public class FiltroFecha {
    private Contrato.Estado estado;
    private LocalDate fechaI;
    private LocalDate fechaF;

    public FiltroFecha(LocalDate fechaI, LocalDate fechaF) {
        this.estado = Contrato.Estado.CANCELADO;
        this.fechaI = fechaI;
        this.fechaF = fechaF;
    }

    public Contrato.Estado getEstado() {
        return estado;
    }

    public void setEstado(Contrato.Estado estado) {
        this.estado = estado;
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
}
