package org.dto;

import org.models.Contrato;

import java.time.LocalDate;

public class FiltroOpcional {
    private String nombre;
    private Contrato.Tipo tipo;
    private LocalDate fechaI;
    private LocalDate fechaF;
    private double montoInicial;
    private double montoFinal;

    public FiltroOpcional(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Contrato.Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Contrato.Tipo tipo) {
        this.tipo = tipo;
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

    public double getMontoInicial() {
        return montoInicial;
    }

    public void setMontoInicial(double montoInicial) {
        this.montoInicial = montoInicial;
    }

    public double getMontoFinal() {
        return montoFinal;
    }

    public void setMontoFinal(double montoFinal) {
        this.montoFinal = montoFinal;
    }
}
