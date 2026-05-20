package org.dto;

public class RegistrarPagoDto {
    private Long idCochera;
    private double monto;

    public RegistrarPagoDto(Long idCochera, double monto) {
        this.idCochera = idCochera;
        this.monto = monto;
    }

    public Long getIdCochera() {
        return idCochera;
    }

    public void setIdCochera(Long idCochera) {
        this.idCochera = idCochera;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
