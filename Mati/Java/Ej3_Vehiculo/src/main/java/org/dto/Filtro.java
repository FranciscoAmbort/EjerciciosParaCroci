package org.dto;

import org.models.Reserva;

import java.time.LocalDate;

public class Filtro {
    private String nombreCliente;
    private LocalDate fechaI;
    private LocalDate fechaF;
    private Reserva.Estado estado;
    private String marca;

    public Filtro(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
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

    public Reserva.Estado getEstado() {
        return estado;
    }

    public void setEstado(Reserva.Estado estado) {
        this.estado = estado;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}
