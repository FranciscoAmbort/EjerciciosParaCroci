package org.dto;

import org.models.Pago;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PagoDto {
    private long pagoId;
    private long idCredito;
    private LocalDate fecha;
    private double monto;

    public PagoDto(long pagoId, long creditoDto, LocalDate fecha, double monto) {
        this.pagoId = pagoId;
        this.idCredito = creditoDto;
        this.fecha = fecha;
        this.monto = monto;
    }

    public long getPagoId() {
        return pagoId;
    }

    public void setPagoId(long pagoId) {
        this.pagoId = pagoId;
    }

    public long getCreditoDto() {
        return idCredito;
    }

    public void setCreditoDto(long creditoDto) {
        this.idCredito = creditoDto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

}
