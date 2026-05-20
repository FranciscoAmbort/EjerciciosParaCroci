package org;

import org.dto.Filtro;
import org.dto.ProductoDto;
import org.service.Logica;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Bienvenido al ejercicio de joins: ");
        Logica logica= Logica.getInstance();
        /*var resultados= logica.JoinBasicoProdYCategoria();
        for(Object[] resultado:resultados){
            System.out.println("Producto: "+ resultado[0]+" Categoria: " +resultado[1]);
        }
        var productos= logica.LeftJoinDeProducto();
        for(ProductoDto p:productos){
            System.out.println("Producto: "+ p.getNombreProducto()+" Categoria: " + p.getNombreCategoria());
        }
        */
        var resultado = logica.RightJoinCategoriaYProducto();
        for(Object[] r:resultado){
            System.out.println("Categoria: "+ r[0]+" Producto: " + r[1]);
        }

    }
}