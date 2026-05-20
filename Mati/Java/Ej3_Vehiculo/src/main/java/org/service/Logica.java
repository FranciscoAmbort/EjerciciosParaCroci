package org.service;

import jakarta.persistence.criteria.*;
import org.dto.*;
import org.hibernate.Session;
import org.models.Reserva;
import org.models.Vehiculo;
import org.utils.HibernateUtil;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Logica {
    private static Logica instance;
    private Logica(){}
    public static Logica getInstance(){
        if(instance==null){
            instance= new Logica();
        }
        return instance;
    }
    public Resultado CrearReserva(CrearReservaDto datos){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Vehiculo> query= cb.createQuery(Vehiculo.class);
            Root<Vehiculo> vehiculo= query.from(Vehiculo.class);
            Predicate filtro= cb.equal(vehiculo.get("id"),datos.getId());
            query.select(vehiculo).where(filtro);
            List<Vehiculo> vehiculos= session.createQuery(query).getResultList();
            if(vehiculos.isEmpty() ||vehiculos.getFirst().getDisponibilidad()!=true){
                return new Resultado(false,"el vehiculo no existe o no esta disponible");
            }
            session.beginTransaction();
            Vehiculo vehiculoReserva= vehiculos.getFirst();
            double dias= ChronoUnit.DAYS.between(datos.getFechaI(),datos.getFechaF());
            double costoTotal= dias*vehiculoReserva.getMonto();
            Reserva reserva= new Reserva(datos.getNombreCliente(),vehiculoReserva,datos.getFechaI(),datos.getFechaF(),costoTotal);
            vehiculoReserva.getReservas().add(reserva);
            vehiculoReserva.setDisponible(false);
            session.getTransaction().commit();
            return new Resultado(true,"reserva creada con exito");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Resultado FinalizarReserva(FinalizarReservaDto parametros){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Reserva> query= cb.createQuery(Reserva.class);
            Root<Reserva> reserva= query.from(Reserva.class);
            List<Predicate> filtro= new ArrayList<>();
            filtro.add(cb.equal(reserva.get("id"),parametros.getIdReserva()));
            filtro.add(cb.equal(reserva.get("estado"), Reserva.Estado.RESERVED));
            query.select(reserva).where(filtro.toArray(new Predicate[0]));
            List<Reserva> reservas= session.createQuery(query).getResultList();
            if(reservas.isEmpty()){
                return new Resultado(false,"no se encontro la reserva o no estaba en estado reservado");
            }
            session.beginTransaction();
            Reserva r= reservas.getFirst();
            if(parametros.getFecha().isAfter(r.getFechaFin())){
                double diasExtras= ChronoUnit.DAYS.between(r.getFechaFin(),parametros.getFecha());
                double extra= r.getCosto()*0.10;
                double costoNuevo= r.getCosto()+(diasExtras*extra);
                r.setCosto(costoNuevo);
            }
            r.setEstado(Reserva.Estado.COMPLETED);
            r.getVehiculo().setDisponible(true);
            session.getTransaction().commit();
            return new Resultado(true,"reserva finalizada con exito");
        }
    }
    public List<ReservaDto> BuscarReservas(Filtro f){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Reserva> query= cb.createQuery(Reserva.class);
            Root<Reserva> reserva= query.from(Reserva.class);
            Join<Reserva,Vehiculo> vehiculo= reserva.join("vehiculo");
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.equal(reserva.get("nombre"),f.getNombreCliente()));
            if(f.getFechaI()!=null &&f.getFechaF()!=null){
                filtros.add(cb.between(reserva.get("fechaInicio"),f.getFechaI(),f.getFechaF()));
            }
            if(f.getEstado()!=null){
                filtros.add(cb.equal(reserva.get("estado"),f.getEstado()));
            }
            if(f.getMarca()!=null){
                filtros.add(cb.like(vehiculo.get("marca"),"%"+f.getMarca()+"%"));
            }
            query.select(reserva).where(cb.and(filtros.toArray(new Predicate[0]))).orderBy(cb.desc(reserva.get("fechaInicio")));
            List<Reserva> reservas= session.createQuery(query).getResultList();
            return ConvertirLista(reservas);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    private List<ReservaDto> ConvertirLista(List<Reserva> reservas){
        List<ReservaDto> reservasDtos= new ArrayList<>();
        if(reservas.isEmpty()){
            return reservasDtos;
        }
        for (Reserva r:reservas){
            ReservaDto rDto= new ReservaDto(r.getId(),r.getNombre(),r.getVehiculo(),r.getFechaInicio(),r.getFechaFin(),r.getCosto(),r.getEstado());
            reservasDtos.add(rDto);
        }
        return reservasDtos;
    }
}
