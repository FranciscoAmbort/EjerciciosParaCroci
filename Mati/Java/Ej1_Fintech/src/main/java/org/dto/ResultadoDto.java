package org.dto;

import org.models.Credito;

public class ResultadoDto {
    private Credito.Tipo tipo;
    private Long cantidad;
    private double montoPrestado;

    public ResultadoDto(Credito.Tipo tipo, long cantidad, double montoPrestado) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.montoPrestado = montoPrestado;
    }

    public Credito.Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Credito.Tipo tipo) {
        this.tipo = tipo;
    }

    public long getCantidad() {
        return cantidad;
    }

    public void setCantidad(long cantidad) {
        this.cantidad = cantidad;
    }

    public double getMontoPrestado() {
        return montoPrestado;
    }

    public void setMontoPrestado(double montoPrestado) {
        this.montoPrestado = montoPrestado;
    }
}
