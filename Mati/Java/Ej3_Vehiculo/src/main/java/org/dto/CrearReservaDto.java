package org.dto;

import java.time.LocalDate;

public class CrearReservaDto {
    private String nombreCliente;
    private long id;
    private LocalDate fechaI;
    private LocalDate fechaF;

    public CrearReservaDto(String nombreCliente, long id, LocalDate fechaI, LocalDate fechaF) {
        this.nombreCliente = nombreCliente;
        this.id = id;
        this.fechaI = fechaI;
        this.fechaF = fechaF;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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
