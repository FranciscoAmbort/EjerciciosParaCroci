package org.dto;

import org.models.Reserva;
import org.models.Vehiculo;

import java.time.LocalDate;

public class ReservaDto {
    private long idReserva;
    private String nombreCliente;
    private Vehiculo vehiculo;
    private LocalDate fechaI;
    private LocalDate fechaF;
    private double costoTotal;
    private Reserva.Estado estado;

    public ReservaDto(long idReserva, String nombreCliente, Vehiculo vehiculo, LocalDate fechaI, LocalDate fechaF, double costoTotal, Reserva.Estado estado) {
        this.idReserva = idReserva;
        this.nombreCliente = nombreCliente;
        this.vehiculo = vehiculo;
        this.fechaI = fechaI;
        this.fechaF = fechaF;
        this.costoTotal = costoTotal;
        this.estado = estado;
    }

    public long getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(long idReserva) {
        this.idReserva = idReserva;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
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

    public double getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }

    public Reserva.Estado getEstado() {
        return estado;
    }

    public void setEstado(Reserva.Estado estado) {
        this.estado = estado;
    }
}
