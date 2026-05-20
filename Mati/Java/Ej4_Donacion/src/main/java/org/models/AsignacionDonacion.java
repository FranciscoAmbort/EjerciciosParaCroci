package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="donation_assignment")
public class AsignacionDonacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="assignment_id")
    private long id;

    @OneToOne
    @JoinColumn(name="donation_id")
    private Donacion donacion;

    @Column(name="notes")
    private String texto;

    @Column(name="assigned_date")
    private LocalDate fecha;

    public AsignacionDonacion(){}
    public AsignacionDonacion(Donacion donacion, String texto, LocalDate fecha) {
        this.donacion = donacion;
        this.texto = texto;
        this.fecha = fecha;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Donacion getDonacion() {
        return donacion;
    }

    public void setDonacion(Donacion donacion) {
        this.donacion = donacion;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
