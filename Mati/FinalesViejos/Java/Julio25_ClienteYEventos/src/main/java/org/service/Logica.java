package org.service;

import jakarta.persistence.criteria.*;
import org.dto.*;
import org.hibernate.Session;
import org.models.Cliente;
import org.models.Evento;
import org.utils.HibernateUtil;

import java.time.LocalDate;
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
    // Crear Evento
    public Resultado CrearEvento(EventoRequest e){
        try(Session session= HibernateUtil.getSession()){
            List<Cliente> clientes= BuscarCliente(e.getIdCliente());
            if (clientes.isEmpty()){
                return new Resultado(false,"no se encontro el cliente que se desea asignar un evento");
            }
            Cliente c= clientes.getFirst();
            session.beginTransaction();
            double precio= 0;
            LocalDate fechaLimite= LocalDate.now().plusDays(30);
            if(e.getTipo()== Evento.Tipo.Seminario ||e.getTipo()== Evento.Tipo.Conferencia){
                if (e.getFecha().isBefore(fechaLimite)) {
                    precio=2000;
                }else{
                    precio=1500;
                }
            }else{
                if (e.getFecha().isBefore(fechaLimite)) {
                    precio=1200;
                }else{
                    precio=900;
                }
            }
            Evento eventoNuevo= new Evento(c,e.getFecha(),e.getDescripcion(),precio,e.getTipo(),e.getEstado());
            c.getEventos().add(eventoNuevo);
            session.persist(eventoNuevo);
            session.persist(c);
            session.getTransaction().commit();
            return new Resultado(true,"evento creado con exito");
        }
    }
    public List<EventoDto> LeerEventosRegistrados(){
        List<EventoDto> eventosDtos= new ArrayList<>();
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Evento> query= cb.createQuery(Evento.class);
            Root<Evento> evento= query.from(Evento.class);
            query.select(evento);
            List<Evento> eventos = session.createQuery(query).getResultList();
            if(eventos.isEmpty()){
                return eventosDtos;
            }
            for(Evento e:eventos){
                EventoDto eDto= new EventoDto(e.getId(),e.getCliente().getId(),e.getFecha(),e.getDescripcion(),e.getPrecio(),e.getTipo(),e.getEstado());
                eventosDtos.add(eDto);
            }
            return eventosDtos;
        }
    }
    public Resultado ActualizarEvento(EventoDto e){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Evento> query= cb.createQuery(Evento.class);
            Root<Evento> evento= query.from(Evento.class);
            query.select(evento).where(cb.equal(evento.get("id"),e.getIdEvento()));
            List<Evento> eventos= session.createQuery(query).getResultList();
            if (eventos.isEmpty()){
                return new Resultado(false,"no se encontro el evento que se desea actualizar");
            }
            Evento eventoActualizar= eventos.getFirst();
            session.beginTransaction();
            double precio= 0;
            LocalDate fechaLimite= LocalDate.now().plusDays(30);
            if(e.getTipo()== Evento.Tipo.Seminario ||e.getTipo()== Evento.Tipo.Seminario){
                if (e.getFecha().isBefore(fechaLimite)) {
                    precio=2000;
                }else{
                    precio=1500;
                }
            }else{
                if (e.getFecha().isBefore(fechaLimite)) {
                    precio=1200;
                }else{
                    precio=900;
                }
            }
            List<Cliente> clientes= BuscarCliente(e.getIdCliente());
            if (clientes.isEmpty()){
                session.getTransaction().rollback();
                return new Resultado(false,"no se encontro el cliente");
            }
            eventoActualizar.setPrecio(precio);
            eventoActualizar.setEstado(e.getEstado());
            eventoActualizar.setTipo(e.getTipo());
            eventoActualizar.setFecha(e.getFecha());
            eventoActualizar.setDescripcion(e.getDescripcion());
            eventoActualizar.setCliente(clientes.getFirst());
            session.persist(eventoActualizar);
            session.getTransaction().commit();
            return new Resultado(true,"evento actualizado con exito");
        }
    }
    public Resultado EliminarEvento(EliminarDto e){
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Evento> query= cb.createQuery(Evento.class);
            Root<Evento> evento= query.from(Evento.class);
            Predicate f= cb.equal(evento.get("id"),e.getId());
            query.select(evento).where(f);
            List<Evento> eventos= session.createQuery(query).getResultList();
            if(eventos.isEmpty()){
                return new Resultado(false,"no se encontro el evento que desea eliminar");
            }
            Evento ev= eventos.getFirst();
            session.beginTransaction();
            session.remove(ev);
            session.getTransaction().commit();
            return new Resultado(true,"evento eliminado con exito");
        }
    }

    //Buscar Cliente con filtro
    public List<ClienteDto> BuscarClientesConFiltro(Filtro f){
        List<ClienteDto> clientesDtos= new ArrayList<>();
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Cliente> query= cb.createQuery(Cliente.class);
            Root<Cliente> cliente= query.from(Cliente.class);
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.like(cliente.get("nombre"),"%"+f.getNombre()+"%"));
            filtros.add(cb.like(cliente.get("direccion"),"%"+f.getDireccion()+"%"));
            if(f.getEvento()){
                Join<Cliente,Evento> evento= cliente.join("eventos", JoinType.INNER);
                filtros.add(cb.greaterThan(evento.get("fecha"),LocalDate.now()));
                query.distinct(true);
            }
            query.select(cliente).where(cb.and(filtros.toArray(new Predicate[0])));
            List<Cliente> clientes= session.createQuery(query).getResultList();
            if(clientes.isEmpty()){
                return clientesDtos;
            }
            for(Cliente c:clientes){
                ClienteDto cDto= new ClienteDto(c.getId(),c.getNombre(),c.getDireccion(),c.getEmail(),c.getTelefono());
                clientesDtos.add(cDto);
            }
            return clientesDtos;
        }
    }

    //Buscar Eventos con filtro
    public List<EventoAgrupado> BuscarEventos(FiltroEvento f){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<EventoAgrupado> query= cb.createQuery(EventoAgrupado.class);
            Root<Evento> evento= query.from(Evento.class);
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.equal(evento.get("cliente").get("id"),f.getIdCliente()));
            filtros.add(cb.between(evento.get("fecha"),f.getFechaDesde(),f.getFechaHasta()));
            Path<LocalDate> fechaAgrupada= evento.get("fecha");
            Expression<Long> cantidad= cb.count(fechaAgrupada);
            Expression<Double> sumaGanancia= cb.sum(evento.get("precio"));
            query.select(cb.construct(EventoAgrupado.class,fechaAgrupada,cantidad,sumaGanancia)).where(cb.and(filtros.toArray(new Predicate[0]))).groupBy(fechaAgrupada);
            return session.createQuery(query).getResultList();
        }
    }
    private List<Cliente> BuscarCliente(long id){
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Cliente> query= cb.createQuery(Cliente.class);
            Root<Cliente> cliente=query.from(Cliente.class);
            query.select(cliente).where(cb.equal(cliente.get("id"),id));
            return session.createQuery(query).getResultList();
        }
    }

}
