package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="rent_payment")
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="rent_payment")
    private long id;

    @ManyToOne()
    @JoinColumn(name="contract_id")
    private Contrato contrato;

    @Column(name="pay_date")
    private LocalDate fecha;

    @Column(name="amount")
    private double monto;
    public Pago(){}

    public Pago(Contrato contrato, LocalDate fecha, double monto) {
        this.contrato = contrato;
        this.fecha = fecha;
        this.monto = monto;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Contrato getContrato() {
        return contrato;
    }

    public void setContrato(Contrato contrato) {
        this.contrato = contrato;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
