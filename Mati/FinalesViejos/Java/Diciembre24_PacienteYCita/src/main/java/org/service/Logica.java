package org.service;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.dto.*;
import org.hibernate.Session;
import org.models.Cita;
import org.models.Paciente;
import org.utils.HibernateUtil;

import java.util.ArrayList;
import java.util.List;

public class Logica {
    private static Logica instance;
    private Logica(){}
    public static Logica getInstance(){
        if (instance==null){
            instance= new Logica();
        }
        return instance;
    }
    public Resultado CrearPaciente(PacienteRequest p){
        try(Session session= HibernateUtil.getSession()){
            if (p.getNombre() == null || p.getApellido() == null||p.getTelefono()==null||p.getFechaNacimiento()==null||p.getEmail()==null) {
                return new Resultado(false,"ingrese correctamente los datos");
            }
            session.beginTransaction();
            Paciente paciente= new Paciente(p.getNombre(),p.getApellido(),p.getTelefono(),p.getFechaNacimiento(),p.getEmail());
            session.persist(paciente);
            session.getTransaction().commit();
            return new Resultado(true,"paciente creado con exito");
        }
    }
    public List<PacienteDto> LeerPacientes(){
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Paciente> query= cb.createQuery(Paciente.class);
            Root<Paciente> paciente= query.from(Paciente.class);
            query.select(paciente);
            List<Paciente> pacientes= session.createQuery(query).getResultList();
            List<PacienteDto> pacientesDtos= new ArrayList<>();
            if(pacientes.isEmpty()){
                return pacientesDtos;
            }
            for(Paciente p:pacientes){
                PacienteDto pDto= new PacienteDto(p.getId(),p.getNombre(),p.getApellido(),p.getTelefono(),p.getFechaNacimiento(),p.getEmail());
                pacientesDtos.add(pDto);
            }
            return pacientesDtos;
        }
    }

    public Resultado EliminarPaciente(Parametro parametro){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Paciente> query= cb.createQuery(Paciente.class);
            Root<Paciente> paciente= query.from(Paciente.class);
            query.select(paciente).where(cb.equal(paciente.get("id"),parametro.getId()));
            List<Paciente> pacientes= session.createQuery(query).getResultList();
            if(pacientes.isEmpty()){
                return new Resultado(false, "no se encontro el paciente");
            }
            session.beginTransaction();
            Paciente p= pacientes.getFirst();
            session.remove(p);
            session.getTransaction().commit();
            return new Resultado(true,"paciente eliminado con exito");
        }
    }
    public Resultado ActualizarPaciente(PacienteDto pacienteDto){
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Paciente> query= cb.createQuery(Paciente.class);
            Root<Paciente> paciente= query.from(Paciente.class);
            query.select(paciente).where(cb.equal(paciente.get("id"),pacienteDto.getIdPaciente()));
            List<Paciente> pacientes= session.createQuery(query).getResultList();
            if(pacientes.isEmpty()){
                return new Resultado(false,"paciente no encontrado");
            }
            session.beginTransaction();
            Paciente p= pacientes.getFirst();
            p.setNombre(pacienteDto.getNombre());
            p.setApellido(pacienteDto.getApellido());
            p.setTelefono(pacienteDto.getTelefono());
            p.setFechaNacimiento(pacienteDto.getFechaNacimiento());
            p.setEmail(pacienteDto.getEmail());
            session.persist(p);
            session.getTransaction().commit();
            return new Resultado(true,"paciente actualiado con exito");
        }
    }

    public List<CitaDto> BuscarCitas(Filtro f){
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Cita> query= cb.createQuery(Cita.class);
            Root<Cita> cita= query.from(Cita.class);
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.between(cita.get("fecha"),f.getFechaI(),f.getFechaF()));
            filtros.add(cb.equal(cita.get("estado"),f.getEstado()));
            filtros.add(cb.like(cita.get("motivo"),"%"+f.getMotivo()+"%"));
            query.select(cita).where(cb.and(filtros.toArray(new Predicate[0])));
            List<Cita> citas= session.createQuery(query).getResultList();
            List<CitaDto> citasDtos= new ArrayList<>();
            if (citas.isEmpty()){
                return citasDtos;
            }
            for (Cita c:citas){
                CitaDto cDto= new CitaDto(c.getId(),c.getPaciente().getId(),c.getFecha(),c.getMotivo(),c.getEstado());
                citasDtos.add(cDto);
            }
            return citasDtos;
        }
    }
}
