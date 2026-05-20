package org.dto;

import org.models.Cita;

import java.time.LocalDate;

public class CitaDto {
    private long idCita;
    private long idPaciente;
    private LocalDate fecha;
    private String motivo;
    private Cita.Estado estado;

    public CitaDto(long idCita, long idPaciente, LocalDate fecha, String motivo, Cita.Estado estado) {
        this.idCita = idCita;
        this.idPaciente = idPaciente;
        this.fecha = fecha;
        this.motivo = motivo;
        this.estado = estado;
    }

    public long getIdCita() {
        return idCita;
    }

    public void setIdCita(long idCita) {
        this.idCita = idCita;
    }

    public long getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(long idPaciente) {
        this.idPaciente = idPaciente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Cita.Estado getEstado() {
        return estado;
    }

    public void setEstado(Cita.Estado estado) {
        this.estado = estado;
    }
}
