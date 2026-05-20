package org.dto;

public class Resultado {
    private boolean suceso;
    private String mensaje;

    public Resultado(boolean suceso, String mensaje) {
        this.suceso = suceso;
        this.mensaje = mensaje;
    }

    public boolean getResultado() {
        return suceso;
    }

    public void setSuceso(boolean suceso) {
        this.suceso = suceso;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
