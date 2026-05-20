package org.dto;

import java.time.LocalDate;

public class FinalizarReservaDto {
    private long idReserva;
    private LocalDate fecha;

    public FinalizarReservaDto(long idReserva, LocalDate fecha) {
        this.idReserva = idReserva;
        this.fecha = fecha;
    }

    public long getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(long idReserva) {
        this.idReserva = idReserva;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
