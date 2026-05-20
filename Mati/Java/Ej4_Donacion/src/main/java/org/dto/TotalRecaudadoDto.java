package org.dto;

import org.models.Donacion;

public class TotalRecaudadoDto {
    private Donacion.Tipo tipo;
    private Long cantidad;
    private double montoTotal;

    public TotalRecaudadoDto(Donacion.Tipo tipo, Long cantidad, double montoTotal) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.montoTotal = montoTotal;
    }

    public Donacion.Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Donacion.Tipo tipo) {
        this.tipo = tipo;
    }

    public Long getCantidad() {
        return cantidad;
    }

    public void setCantidad(Long cantidad) {
        this.cantidad = cantidad;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }
}

