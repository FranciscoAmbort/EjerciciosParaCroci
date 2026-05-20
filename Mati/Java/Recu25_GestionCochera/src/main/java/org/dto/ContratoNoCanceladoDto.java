package org.dto;

public class ContratoNoCanceladoDto {
    private double montoEsperado;
    private double montoPagado;
    private double saldo;

    public ContratoNoCanceladoDto(double montoEsperado, double montoPagado, double saldo) {
        this.montoEsperado = montoEsperado;
        this.montoPagado = montoPagado;
        this.saldo = saldo;
    }

    public double getMontoEsperado() {
        return montoEsperado;
    }

    public void setMontoEsperado(double montoEsperado) {
        this.montoEsperado = montoEsperado;
    }

    public double getMontoPagado() {
        return montoPagado;
    }

    public void setMontoPagado(double montoPagado) {
        this.montoPagado = montoPagado;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
