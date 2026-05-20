package org;

import org.dto.TotalCatYEstado;
import org.dto.TotalRecaudadoDto;
import org.service.Logica;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.printf("Bienvenido al sistema de donacion");
        Logica l= new Logica();
        /*
        var totales = l.ConsultaPorTipo();
        for (TotalRecaudadoDto t:totales){
            System.out.println("Tipo:"+ t.getTipo()+" Cantidad: "+ t.getCantidad()+" Monto Total:"+ t.getMontoTotal());
        }
         */
        var totales = l.ConsultaPorCatYEstado();
        for (TotalCatYEstado t:totales){
            System.out.println("Categoria:"+ t.getCategoria()+" Cantidad Recibida: "+ t.getCantRecibida()+" Cant Asignada: "+ t.getCantAsignada()+ " Monto Total: "+ t.getTotal());
        }
    }
}