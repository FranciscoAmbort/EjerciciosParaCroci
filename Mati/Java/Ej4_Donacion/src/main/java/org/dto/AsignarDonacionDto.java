package org.dto;

import java.time.LocalDate;

public class AsignarDonacionDto {
    private long idDonacion;
    private LocalDate fecha;
    private String notas;

    public AsignarDonacionDto(long idDonacion, LocalDate fecha, String notas) {
        this.idDonacion = idDonacion;
        this.fecha = fecha;
        this.notas = notas;
    }

    public long getIdDonacion() {
        return idDonacion;
    }

    public void setIdDonacion(long idDonacion) {
        this.idDonacion = idDonacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }
}
