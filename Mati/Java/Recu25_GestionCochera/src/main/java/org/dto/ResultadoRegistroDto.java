package org.dto;

import org.models.Contrato;

public class ResultadoRegistroDto {
    private long idContrato;
    private double montoPagadoTotal;
    private Contrato.Estado estado;

    public ResultadoRegistroDto(){}
    public ResultadoRegistroDto(long idContrato, double montoPagadoTotal, Contrato.Estado estado) {
        this.idContrato = idContrato;
        this.montoPagadoTotal = montoPagadoTotal;
        this.estado = estado;
    }

    public long getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(long idContrato) {
        this.idContrato = idContrato;
    }

    public double getMontoPagadoTotal() {
        return montoPagadoTotal;
    }

    public void setMontoPagadoTotal(double montoPagadoTotal) {
        this.montoPagadoTotal = montoPagadoTotal;
    }

    public Contrato.Estado getEstado() {
        return estado;
    }

    public void setEstado(Contrato.Estado estado) {
        this.estado = estado;
    }
}
