package org.dto;

import org.models.Credito;

import java.time.LocalDate;

public class FiltroMetodo3 {
    public LocalDate fechaDesde;
    public LocalDate fechaHasta;
    public Credito.Estado estado;

    public FiltroMetodo3(LocalDate fechaDesde, LocalDate fechaHasta) {
        this.fechaDesde = fechaDesde;
        this.fechaHasta = fechaHasta;
        this.estado = Credito.Estado.PAID;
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

    public Credito.Estado getEstado() {
        return estado;
    }

    public void setEstado(Credito.Estado estado) {
        this.estado = estado;
    }
}
