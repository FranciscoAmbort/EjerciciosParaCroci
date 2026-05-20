package org.dto;

public class ResultadoMet4Dto {
    private long idContrato;
    private double totalEsperado;
    private double totalPagado;

    public ResultadoMet4Dto(long idContrato, double totalEsperado, double totalPagado) {
        this.idContrato = idContrato;
        this.totalEsperado = totalEsperado;
        this.totalPagado = totalPagado;
    }

    public long getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(long idContrato) {
        this.idContrato = idContrato;
    }

    public double getTotalEsperado() {
        return totalEsperado;
    }

    public void setTotalEsperado(double totalEsperado) {
        this.totalEsperado = totalEsperado;
    }

    public double getTotalPagado() {
        return totalPagado;
    }

    public void setTotalPagado(double totalPagado) {
        this.totalPagado = totalPagado;
    }
}
