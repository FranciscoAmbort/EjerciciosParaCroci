package org.dto;

public class Parametro {
    private long idCredito;
    private double monto;

    public Parametro(long idCredito, double monto) {
        this.idCredito = idCredito;
        this.monto = monto;
    }

    public long getIdCredito() {
        return idCredito;
    }

    public void setIdCredito(long idCredito) {
        this.idCredito = idCredito;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
