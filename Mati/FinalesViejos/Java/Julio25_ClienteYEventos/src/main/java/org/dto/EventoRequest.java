package org.dto;

import org.models.Evento;

import java.time.LocalDate;

public class EventoRequest {
    private long idCliente;
    private LocalDate fecha;
    private String descripcion;
    private Evento.Tipo tipo;
    private Evento.Estado estado;

    public EventoRequest(long idCliente, LocalDate fecha, String descripcion, Evento.Tipo tipo, Evento.Estado estado) {
        this.idCliente = idCliente;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.estado = estado;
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
