package org.dto;

public class TotalCatYEstado {
    private String categoria;
    private Long cantRecibida;
    private Long cantAsignada;
    private double total;

    public TotalCatYEstado(String categoria, Long cantRecibida, Long cantAsignada, double total) {
        this.categoria = categoria;
        this.cantRecibida = cantRecibida;
        this.cantAsignada = cantAsignada;
        this.total = total;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Long getCantRecibida() {
        return cantRecibida;
    }

    public void setCantRecibida(Long cantRecibida) {
        this.cantRecibida = cantRecibida;
    }

    public Long getCantAsignada() {
        return cantAsignada;
    }

    public void setCantAsignada(Long cantAsignada) {
        this.cantAsignada = cantAsignada;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
