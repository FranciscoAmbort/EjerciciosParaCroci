package org.dto;

import org.models.Credito;
import org.models.Pago;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CreditoDto {
    private long idCredito;
    private String nombre;
    private Credito.Tipo tipo;
    private double monto;
    private double intereses;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Credito.Estado estado;
    private List<PagoDto> pagos;
    public CreditoDto(){}

    public CreditoDto(long idCredito, String nombre, Credito.Tipo tipo, double monto, double intereses, LocalDate fechaInicio, LocalDate fechaFin, Credito.Estado estado) {
        this.idCredito = idCredito;
        this.nombre = nombre;
        this.tipo = tipo;
        this.monto = monto;
        this.intereses = intereses;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.pagos = new ArrayList<>();
    }

    public long getIdCredito() {
        return idCredito;
    }

    public void setIdCredito(long idCredito) {
        this.idCredito = idCredito;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Credito.Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Credito.Tipo tipo) {
        this.tipo = tipo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public double getIntereses() {
        return intereses;
    }

    public void setIntereses(double intereses) {
        this.intereses = intereses;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Credito.Estado getEstado() {
        return estado;
    }

    public void setEstado(Credito.Estado estado) {
        this.estado = estado;
    }

    public List<PagoDto> getPagos() {
        return pagos;
    }

    public void setPagos(List<PagoDto> pagos) {
        this.pagos = pagos;
    }
    public static List<PagoDto> ConvertirLista(List<Pago> pagos){
        List<PagoDto> pagosDtos= new ArrayList<>();
        for (Pago p:pagos){
            PagoDto pDto= new PagoDto(p.getId(),p.getCredito().getId(),p.getFechaPago(),p.getMonto());
            pagosDtos.add(pDto);
        }
        return pagosDtos;
    }
}
