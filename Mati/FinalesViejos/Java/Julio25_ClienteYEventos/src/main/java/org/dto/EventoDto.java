package org.dto;

import org.models.Evento;

import java.time.LocalDate;

public class EventoDto {
    private long idEvento;
    private long idCliente;
    private LocalDate fecha;
    private String descripcion;
    private double precio;
    private Evento.Tipo tipo;
    private Evento.Estado estado;

    public EventoDto(long idEv,long idCliente, LocalDate fecha, String descripcion, double precio, Evento.Tipo tipo, Evento.Estado estado) {
        this.idEvento=idEv;
        this.idCliente = idCliente;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.precio = precio;
        this.tipo = tipo;
        this.estado = estado;
    }

    public long getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(long idEvento) {
        this.idEvento = idEvento;
    }

    public long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(long idCliente) {
        this.idCliente = idCliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Evento.Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Evento.Tipo tipo) {
        this.tipo = tipo;
    }

    public Evento.Estado getEstado() {
        return estado;
    }

    public void setEstado(Evento.Estado estado) {
        this.estado = estado;
    }
}
