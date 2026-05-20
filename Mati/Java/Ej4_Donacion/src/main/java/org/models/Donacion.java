package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="donation")
public class Donacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="donation_id")
    private long id;

    @Column(name="donor_name",nullable = false,length = 100)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(name="donor_type")
    private Tipo tipo;

    @Column(name="amount")
    private double monto;

    @Column(name="donation_date")
    private LocalDate fecha;

    @Column(name="category")
    private String categoria;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private Estado estado;

    @OneToOne(mappedBy = "donacion",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private AsignacionDonacion asignacionDonacion;
    public enum Estado{
        RECEIVED,ASSIGNED
    }
    public enum Tipo{
        INDIVIDUAL,COMPANY
    }
    public Donacion(){}
    public Donacion(String nombre, Tipo tipo, double monto, LocalDate fecha, String categoria) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.monto = monto;
        this.fecha = fecha;
        this.categoria = categoria;
        this.estado= Estado.RECEIVED;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public AsignacionDonacion getAsignacionDonacion() {
        return asignacionDonacion;
    }

    public void setAsignacionDonacion(AsignacionDonacion asignacionDonacion) {
        this.asignacionDonacion = asignacionDonacion;
    }
}
