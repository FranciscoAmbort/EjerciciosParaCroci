package org.dto;

public class Filtro {
    private String nombre;
    private String direccion;
    private boolean tieneEvento;

    public Filtro(String nombre, String direccion, boolean tieneEvento) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.tieneEvento = tieneEvento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean getEvento() {
        return tieneEvento;
    }

    public void setTieneEvento(boolean tieneEvento) {
        this.tieneEvento = tieneEvento;
    }
}
