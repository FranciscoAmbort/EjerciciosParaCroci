package org.service;

import jakarta.persistence.criteria.*;
import org.dto.*;
import org.hibernate.Session;
import org.models.AsignacionDonacion;
import org.models.Donacion;
import org.utils.HibernateUtil;

import java.util.ArrayList;
import java.util.List;

public class Logica {

    //1. Registrar donacion
    public Resultado RegistrarDonacion(RegistrarDonacionDto datos){
        if(datos.getNombre()==null||datos.getTipo()==null|| datos.getMonto()<0 ||datos.getFecha()==null||datos.getCategoria()==null){
            return new Resultado(false,"ingrese correctamente los datos");
        }
        try(Session session= HibernateUtil.getSession()){
            session.beginTransaction();
            Donacion donacion = new Donacion(datos.getNombre(), datos.getTipo(),datos.getMonto(),datos.getFecha(),datos.getCategoria());
            session.persist(donacion);
            session.getTransaction().commit();
            return new Resultado(true,"donacion creada con exito");
        } catch (Exception e) {
            throw new RuntimeException("Error al registrar: "+ e.getMessage());
        }
    }
    //2. Asignar donacion
    public Resultado AsignarDonacion(AsignarDonacionDto asignar){
        if(asignar.getIdDonacion()<=0||asignar.getNotas()==null ||asignar.getFecha()==null){
            return new Resultado(false,"ingrese correctamente los datos");
        }
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Donacion> query= cb.createQuery(Donacion.class);
            Root<Donacion> donacion= query.from(Donacion.class);
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.equal(donacion.get("id"),asignar.getIdDonacion()));
            filtros.add(cb.equal(donacion.get("estado"), Donacion.Estado.RECEIVED));
            query.select(donacion).where(cb.and(filtros.toArray(new Predicate[0])));
            List<Donacion> donacionAsignar= session.createQuery(query).getResultList();
            if(donacionAsignar.isEmpty()){
                return new Resultado(false,"la donacion no se encontro o ya se encuentra asignada");
            }
            session.beginTransaction();
            AsignacionDonacion asignacion = new AsignacionDonacion(donacionAsignar.getFirst(),asignar.getNotas(),asignar.getFecha());
            donacionAsignar.getFirst().setEstado(Donacion.Estado.ASSIGNED);
            donacionAsignar.getFirst().setAsignacionDonacion(asignacion);
            session.persist(donacionAsignar.getFirst());
            session.persist(asignacion);
            session.getTransaction().commit();
            return new Resultado(true,"donacion asignada con exito");
        }
    }
    //3. Total Recaudado por tipo
    public List<TotalRecaudadoDto> ConsultaPorTipo(){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<TotalRecaudadoDto> query= cb.createQuery(TotalRecaudadoDto.class);
            Root<Donacion> donacion= query.from(Donacion.class);
            Path<Donacion.Tipo> tipo= donacion.get("tipo");
            Expression<Long> cantidad= cb.count(tipo);
            Expression<Double> suma= cb.sum(donacion.get("monto"));
            query.select(cb.construct(TotalRecaudadoDto.class,tipo,cantidad,suma)).groupBy(tipo);
            return session.createQuery(query).getResultList();
        }
    }

    //4. Consulta por Categoria y estado
    public List<TotalCatYEstado> ConsultaPorCatYEstado(){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<TotalCatYEstado> query= cb.createQuery(TotalCatYEstado.class);
            Root<Donacion> donacion= query.from(Donacion.class);
            Path<String> categoria= donacion.get("categoria");
            Expression<Long> cantRecibida= cb.sum(cb.<Long>selectCase().when(cb.equal(donacion.get("estado"), Donacion.Estado.RECEIVED),1L).otherwise(0L));
            Expression<Long> cantAsignada= cb.sum(cb.<Long>selectCase().when(cb.equal(donacion.get("estado"), Donacion.Estado.ASSIGNED),1L).otherwise(0L));
            Expression<Double> suma= cb.sum(donacion.get("monto"));
            query.select(cb.construct(TotalCatYEstado.class,categoria,cantRecibida,cantAsignada,suma)).groupBy(categoria).orderBy(cb.desc(suma));
            return session.createQuery(query).getResultList();
        }
    }
}
