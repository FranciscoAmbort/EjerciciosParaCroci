package org;

import org.dto.FiltroFecha;
import org.dto.ResultadoMet3Dto;
import org.dto.ResultadoMet4Dto;
import org.service.Logica;

import java.time.LocalDate;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.printf("Gestion de contratos y pagos");
        Logica l= Logica.getInstance();
        FiltroFecha f= new FiltroFecha(LocalDate.of(2024,1,1),LocalDate.of(2025,1,1));
        List<ResultadoMet3Dto> resultados= l.ContratosCancelados(f);
        for(ResultadoMet3Dto r:resultados){
            System.out.println("tipo: "+ r.getTipo()+" cantidad: "+r.getCantidad()+" monto total cobrado: "+ r.getSuma());
        }
        List<ResultadoMet4Dto> resultadosActivos= l.ContratosActivosOVencidos();
        for (ResultadoMet4Dto r:resultadosActivos){
            System.out.println("Id: "+ r.getIdContrato()+" esperado: "+r.getTotalEsperado()+" monto total cobrado: "+ r.getTotalPagado());
        }
    }
}