package org.dto;

public class Resultado {
    private boolean resultado;
    private String mensaje;

    public Resultado(boolean resultado, String mensaje) {
        this.resultado = resultado;
        this.mensaje = mensaje;
    }

    public boolean getResultado() {
        return resultado;
    }

    public void setResultado(boolean resultado) {
        this.resultado = resultado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
