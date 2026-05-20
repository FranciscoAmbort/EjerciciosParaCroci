package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="Eventos")
public class Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idEvento")
    private long id;

    @ManyToOne
    @JoinColumn(name="idCliente")
    private Cliente cliente;

    @Column(name="fechaEvento")
    private LocalDate fecha;

    @Column(name="descripcion")
    private String descripcion;

    @Column(name="precio")
    private double precio;

    @Enumerated(EnumType.STRING)
    @Column(name="tipoEvento")
    private Tipo tipo;

    @Enumerated(EnumType.STRING)
    @Column(name="estado")
    private Estado estado;
    public Evento(){}

    public Evento(Cliente cliente, LocalDate fecha, String descripcion, double precio, Tipo tipo, Estado estado) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.precio = precio;
        this.tipo = tipo;
        this.estado = estado;
    }

    public enum Tipo{Conferencia,Seminario,Taller}
    public enum Estado{Planeado,EnProceso,Finalizado}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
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

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
