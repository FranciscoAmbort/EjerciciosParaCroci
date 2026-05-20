package org.dto;

import jakarta.persistence.criteria.*;
import org.hibernate.Session;
import org.models.Contrato;
import org.models.Pago;
import org.utils.HibernateUtil;

import java.util.List;

public class ResultadoMet4 {
    private double montoEsperado;
    private double montoPagado;

    public ResultadoMet4(double montoEsperado, double montoPagado) {
        this.montoEsperado = montoEsperado;
        this.montoPagado = montoPagado;
    }

    public double getMontoEsperado() {
        return montoEsperado;
    }

    public void setMontoEsperado(double montoEsperado) {
        this.montoEsperado = montoEsperado;
    }

    public double getMontoPagado() {
        return montoPagado;
    }

    public void setMontoPagado(double montoPagado) {
        this.montoPagado = montoPagado;
    }
}
