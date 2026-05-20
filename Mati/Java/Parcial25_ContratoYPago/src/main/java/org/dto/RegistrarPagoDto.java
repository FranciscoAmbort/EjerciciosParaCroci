package org.dto;

public class RegistrarPagoDto {
    private long id;
    private double monto;

    public RegistrarPagoDto(long id, double monto) {
        this.id = id;
        this.monto = monto;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
