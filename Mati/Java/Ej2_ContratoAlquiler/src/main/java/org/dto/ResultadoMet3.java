package org.dto;

import org.models.Contrato;

public class ResultadoMet3 {
    private Contrato.Tipo tipo;
    private Long cantidad;
    private double montoTotal;

    public ResultadoMet3(Contrato.Tipo tipo, Long cantidad, double montoTotal) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.montoTotal = montoTotal;
    }

    public Contrato.Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Contrato.Tipo tipo) {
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
