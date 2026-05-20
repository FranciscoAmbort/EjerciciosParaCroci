package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="contrato_cochera")
public class Contrato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_contrato")
    private long id;

    @Column(name="nombre_cliente")
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(name="tipo_cochera",nullable = false)
    public Tipo tipo;

    @Column(name="tarifa_mensual")
    private double tarifa;

    @Column(name="fecha_inicio")
    private LocalDate fechaI;

    @Column(name="fecha_fin")
    private LocalDate fechaF;

    @Enumerated(EnumType.STRING)
    @Column(name="estado",nullable = false)
    public Estado estado;

    @OneToMany(mappedBy = "contrato",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Pago> pagos;
    public Contrato(){}

    public Contrato(String nombre, Tipo tipo, double tarifa, LocalDate fechaI, LocalDate fechaf) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.tarifa = tarifa;
        this.fechaI = fechaI;
        this.fechaF = fechaf;
        this.estado=Estado.ACTIVO;
        this.pagos=new ArrayList<>();
    }

    public enum Tipo{
        CUBIERTA,DESCUBIERTA,PREMIUM
    }
    public enum Estado{
        ACTIVO,CANCELADO,VENCIDO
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

    public double getTarifa() {
        return tarifa;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;
    }

    public LocalDate getFechaI() {
        return fechaI;
    }

    public void setFechaI(LocalDate fechaI) {
        this.fechaI = fechaI;
    }

    public LocalDate getFechaf() {
        return fechaF;
    }

    public void setFechaf(LocalDate fechaf) {
        this.fechaF = fechaf;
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
