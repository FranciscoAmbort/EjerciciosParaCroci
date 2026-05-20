package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="payment")
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="payment_id")
    private long id;

    @ManyToOne
    @JoinColumn(name="credit_id")
    private Credito credito;

    @Column(name="pay_date")
    private LocalDate fechaPago;

    @Column(name="amount")
    private double monto;
    public Pago(){}

    public Pago(Credito credito, LocalDate fechaPago, double monto) {
        this.credito = credito;
        this.fechaPago = fechaPago;
        this.monto = monto;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Credito getCredito() {
        return credito;
    }

    public void setCredito(Credito credito) {
        this.credito = credito;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDate fechaPago) {
        this.fechaPago = fechaPago;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}

