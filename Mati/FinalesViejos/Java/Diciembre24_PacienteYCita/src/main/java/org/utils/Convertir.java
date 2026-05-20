package org.utils;

import org.dto.PacienteDto;
import org.models.Paciente;

public class Convertir {
    public PacienteDto ConvertirPacienteAPacienteDto(Paciente p){
        return new PacienteDto(p.getId(),p.getNombre(),p.getApellido(),p.getTelefono(),p.getFechaNacimiento(),p.getEmail());
    }
}
