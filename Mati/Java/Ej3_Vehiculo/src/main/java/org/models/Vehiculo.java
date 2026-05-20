package org.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="vehicle")
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vehicle_id")
    private long id;

    @Column(name = "plate_number")
    private String patente;

    @Column(name="brand")
    private String marca;

    @Column(name="model")
    private String modelo;

    @Column(name="daily_rate")
    private double monto;

    @Column(name="available")
    private boolean disponible;

    @OneToMany(mappedBy = "vehiculo",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Reserva> reservas;
    public Vehiculo(){}

    public Vehiculo(String patente, String marca, String modelo, double monto) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.monto = monto;
        this.disponible= true;
        this.reservas= new ArrayList<>();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public boolean getDisponibilidad() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }
}
