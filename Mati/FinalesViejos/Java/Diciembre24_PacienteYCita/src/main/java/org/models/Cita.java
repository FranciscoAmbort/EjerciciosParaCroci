package org.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="citas")
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="cita_Id")
    private long id;

    @ManyToOne
    @JoinColumn(name="paciente_id")
    private Paciente paciente;

    @Column(name="fecha")
    private LocalDate fecha;

    @Column(name="motivo")
    private String motivo;

    @Enumerated(EnumType.STRING)
    @Column(name="estado")
    private Estado estado;
    public Cita(){}

    public Cita(Paciente paciente, LocalDate fecha, String motivo, Estado estado) {
        this.paciente = paciente;
        this.fecha = fecha;
        this.motivo = motivo;
        this.estado = estado;
    }
    public enum Estado{CANCELADA,PENDIENTE,COMPLETADA}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
