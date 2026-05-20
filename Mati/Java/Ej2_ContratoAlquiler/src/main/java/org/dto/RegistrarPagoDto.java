package org.dto;

public class RegistrarPagoDto {
    private long idContrato;
    private double monto;

    public RegistrarPagoDto(long idContrado, double monto) {
        this.idContrato = idContrado;
        this.monto = monto;
    }

    public long getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(long idContrato) {
        this.idContrato = idContrato;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
