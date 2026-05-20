package org;

import org.dto.ResultadoMet4;
import org.service.Logica;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Bienvenido a la gestion de alquileres");
        Logica l= Logica.getInstance();

        var resultado = l.BuscarContratosNoCompletados();
        for (ResultadoMet4 r:resultado){
            System.out.println("Esperado:" + r.getMontoEsperado()+" Cobrado: "+ r.getMontoPagado());
        }
    }
}