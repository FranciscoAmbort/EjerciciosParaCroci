package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="credit")
public class Credito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="credit_id")
    private long id;

    @Column(name="client_name",nullable = false)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(name="credit_type")
    private Tipo tipo;

    @Column(name="principal_amount")
    private double monto;

    @Column(name="interest_rate")
    private double intereses;

    @Column(name="start_date")
    private LocalDate fechaInicio;

    @Column(name="due_date")
    private LocalDate fechaFin;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private Estado estado;

    @OneToMany(mappedBy = "credito",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    public List<Pago> pagos;

    public enum Tipo{
        PERSONAL,BUSINESS
    }
    public enum Estado{
        ACTIVE,PAID,OVERDUE
    }
    public Credito(){}
    public Credito(String nombre, Tipo tipo, double monto, double intereses, LocalDate fechaInicio, LocalDate fechaFin) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.monto = monto;
        this.intereses = intereses;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = Estado.ACTIVE;
        this.pagos = new ArrayList<>();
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

    public double getIntereses() {
        return intereses;
    }

    public void setIntereses(double intereses) {
        this.intereses = intereses;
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

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public List<Pago> getPagos() {
        return pagos;
    }

    public void setPagos(List<Pago> pagos) {
        this.pagos = pagos;
    }
}
