package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="reservation")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="reservation_id")
    private long id;

    @Column(name="client_name")
    private String nombre;

    @ManyToOne
    @JoinColumn(name="vehicle_id")
    private Vehiculo vehiculo;

    @Column(name="start_date")
    private LocalDate fechaInicio;

    @Column(name="end_date")
    private LocalDate fechaFin;

    @Column(name="total_cost")
    private double costo;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private Estado estado;
    public Reserva(){};

    public Reserva(String nombre, Vehiculo vehiculo, LocalDate fechaInicio, LocalDate fechaFin, double costo) {
        this.nombre = nombre;
        this.vehiculo = vehiculo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.costo = costo;
        this.estado= Estado.RESERVED;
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

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public enum Estado{
        RESERVED,COMPLETED,CANCELLED
    }

}
