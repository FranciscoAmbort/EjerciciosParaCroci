package org.dto;

import org.models.Cita;

import java.time.LocalDate;

public class Filtro {
    private LocalDate fechaI;
    private LocalDate fechaF;
    private Cita.Estado estado;
    private String motivo;

    public Filtro(LocalDate fechaI, LocalDate fechaF, Cita.Estado estado, String motivo) {
        this.fechaI = fechaI;
        this.fechaF = fechaF;
        this.estado = estado;
        this.motivo = motivo;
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

    public Cita.Estado getEstado() {
        return estado;
    }

    public void setEstado(Cita.Estado estado) {
        this.estado = estado;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
}
