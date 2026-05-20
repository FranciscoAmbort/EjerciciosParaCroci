package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="pago_servicio")
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_pago")
    private long id;

    @ManyToOne
    @JoinColumn(name="id_contrato")
    private Contrato contrato;

    @Column(name="fecha_pago")
    private LocalDate fechaPago;

    @Column(name="monto")
    private double monto;
    public Pago(){}

    public Pago(Contrato contrato, LocalDate fechaPago, double monto) {
        this.contrato = contrato;
        this.fechaPago = fechaPago;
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
