package org;

import org.dto.FiltroMetodo3;
import org.dto.ResultadoDto;
import org.dto.ResultadoMet4Dto;
import org.service.Logica;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Ejercicio de creditos");
        Logica l= Logica.getInstance();
        /*
        FiltroMetodo3 f= new FiltroMetodo3(LocalDate.of(2024,11,1),LocalDate.of(2024,12,1));
        var resultado= l.ConsultaCreditosFinalizados(f);
        for(ResultadoDto r:resultado){
            System.out.println("Tipo:"+ r.getTipo() +"Cantidad:"+r.getCantidad()+"Monto"+r.getMontoPrestado());
        }

         */
        var resultadoMetodo4= l.ConsultaCreditosNoFinalizados();
        for (ResultadoMet4Dto r:resultadoMetodo4){
            System.out.println(" Nombre: "+r.getNombre()+" Prestado: "+r.getCantidadPrestada()+" Cobrada: "+r.getCantidadPagada());
        }
    }
}