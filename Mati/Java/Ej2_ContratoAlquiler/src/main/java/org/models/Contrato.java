package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="rental_contract")
public class Contrato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="contract_id")
    private long id;

    @Column(name="tenant_name",nullable = false,length = 80)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(name="property_type")
    private Tipo tipo;

    @Column(name="monthly_rent")
    private double monto;

    @Column(name="start_date")
    private LocalDate fechaI;

    @Column(name="end_date")
    private LocalDate fechaF;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private Estado estado;

    @OneToMany(mappedBy = "contrato",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Pago> pagos;

    public enum Tipo{HOUSE,APARTMENTM,OFFICE}
    public enum Estado{ACTIVE,COMPLETED,OVERDUE}
    public Contrato(){}
    public Contrato(String nombre, Tipo tipo, double monto, LocalDate fechaI, LocalDate fechaF) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.monto = monto;
        this.fechaI = fechaI;
        this.fechaF = fechaF;
        this.estado= Estado.ACTIVE;
        this.pagos= new ArrayList<>();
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
