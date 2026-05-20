package org.dto;

import java.time.LocalDate;

public class EventoAgrupado {
    private LocalDate fecha;
    private Long cantidad;
    private double sumaGanancias;

    public EventoAgrupado(LocalDate fecha, Long cantidad, double sumaGanancias) {
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.sumaGanancias = sumaGanancias;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Long getCantidad() {
        return cantidad;
    }

    public void setCantidad(Long cantidad) {
        this.cantidad = cantidad;
    }

    public double getSumaGanancias() {
        return sumaGanancias;
    }

    public void setSumaGanancias(double sumaGanancias) {
        this.sumaGanancias = sumaGanancias;
    }
}
