package org;

import org.dto.EventoAgrupado;
import org.dto.FiltroEvento;
import org.service.Logica;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.printf("Gestion de Eventos:");
        Logica l= Logica.getInstance();
        FiltroEvento f= new FiltroEvento(1, LocalDate.of(2025,1,1),LocalDate.of(2026,1,1));
        var resultado = l.BuscarEventos(f);
        for(EventoAgrupado e:resultado){
            System.out.println("Fecha: "+ e.getFecha()+ " Cantidad: "+e.getCantidad()+" Suma Ganancias: "+e.getSumaGanancias());
        }
    }
}