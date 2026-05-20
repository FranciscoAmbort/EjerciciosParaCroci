package org.dto;

import org.models.Contrato;

public class ResultadoMet1Dto {
    private long idContrato;
    private double montoPagado;
    private Contrato.Estado estado;

    public ResultadoMet1Dto(long idContrato, double montoPagado, Contrato.Estado estado) {
        this.idContrato = idContrato;
        this.montoPagado = montoPagado;
        this.estado = estado;
    }

    public long getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(long idContrato) {
        this.idContrato = idContrato;
    }

    public double getMontoPagado() {
        return montoPagado;
    }

    public void setMontoPagado(double montoPagado) {
        this.montoPagado = montoPagado;
    }

    public Contrato.Estado getEstado() {
        return estado;
    }

    public void setEstado(Contrato.Estado estado) {
        this.estado = estado;
    }
}
