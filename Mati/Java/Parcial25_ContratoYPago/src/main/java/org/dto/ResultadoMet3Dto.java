package org.dto;

import org.models.Contrato;

public class ResultadoMet3Dto {
    private Contrato.Tipo tipo;
    private Long cantidad;
    private double suma;

    public ResultadoMet3Dto(Contrato.Tipo tipo, Long cantidad, double suma) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.suma = suma;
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

    public double getSuma() {
        return suma;
    }

    public void setSuma(double suma) {
        this.suma = suma;
    }
}
