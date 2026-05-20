package org.dto;

import java.time.LocalDate;

public class FiltroEvento {
    private long idCliente;
    private LocalDate fechaDesde;
    private LocalDate fechaHasta;

    public FiltroEvento(long idCliente, LocalDate fechaDesde, LocalDate fechaHasta) {
        this.idCliente = idCliente;
        this.fechaDesde = fechaDesde;
        this.fechaHasta = fechaHasta;
    }

    public long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(long idCliente) {
        this.idCliente = idCliente;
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
}
