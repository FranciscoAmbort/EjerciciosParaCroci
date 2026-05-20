package org.dto;

import java.util.List;

public class CategoriaDto {
    private long id;
    private String nombre;
    private List<ProductoDto> productosDto;

    public CategoriaDto(){}
    public CategoriaDto(long id, String nombre, List<ProductoDto> productosDto) {
        this.id = id;
        this.nombre = nombre;
        this.productosDto = productosDto;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<ProductoDto> getProductosDto() {
        return productosDto;
    }

    public void setProductosDto(List<ProductoDto> productosDto) {
        this.productosDto = productosDto;
    }
}
