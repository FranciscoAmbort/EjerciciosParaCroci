package org.service;

import jakarta.persistence.criteria.*;
import org.dto.*;
import org.hibernate.Session;
import org.models.Contrato;
import org.models.Pago;
import org.utils.HibernateUtil;

import java.time.LocalDate;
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
    //1. Registrar Pago y actualizar estado
    public Resultado RegistrarPago(RegistrarPagoDto r){
        if(r.getMonto()<0){
            return new Resultado(false,"ingrese correctamente el monto");
        }
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Contrato> query= cb.createQuery(Contrato.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            Predicate filtro= cb.equal(contrato.get("id"),r.getIdContrato());
            query.select(contrato).where(filtro);
            List<Contrato> contratos= session.createQuery(query).getResultList();
            if(contratos.isEmpty()){
                return new Resultado(false,"no se encontro el contrato");
            }
            session.beginTransaction();
            Contrato c= contratos.getFirst();
            Pago p = new Pago(c,LocalDate.now(),r.getMonto());
            c.getPagos().add(p);
            double duracion= ChronoUnit.MONTHS.between(c.getFechaI(),c.getFechaF());
            if(duracion==0){
                duracion++;
            }
            double montoEsperado= duracion*c.getMonto();
            double suma= c.getPagos().stream().mapToDouble(Pago::getMonto).sum();
            if(suma>=montoEsperado){
                c.setEstado(Contrato.Estado.COMPLETED);
            }else{
                if(c.getFechaF().isBefore(LocalDate.now())){
                    c.setEstado(Contrato.Estado.OVERDUE);
                }
            }
            session.persist(p);
            session.persist(c);
            session.getTransaction().commit();
            return new Resultado(true,"pago registrado con exito");
        }
    }

    //2. Busqueda de contratos por inquilinos
    public List<ContratoDto> BuscarContratosConFiltros(FiltroOpcional f){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Contrato> query= cb.createQuery(Contrato.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.equal(contrato.get("nombre"),f.getNombre()));
            if(f.getTipo()!=null){
                filtros.add(cb.equal(contrato.get("tipo"),f.getTipo()));
            }
            if(f.getFechaI()!=null &&f.getFechaF()!=null){
                filtros.add(cb.between(contrato.get("fechaI"),f.getFechaI(),f.getFechaF()));
            }
            if(f.getMontoFinal()>0 &&f.getMontoInicial()>0){
                filtros.add(cb.between(contrato.get("monto"),f.getMontoInicial(),f.getMontoFinal()));
            }
            query.select(contrato).where(cb.and(filtros.toArray(new Predicate[0]))).orderBy(cb.desc(contrato.get("fechaI")));
            List<Contrato> contratos= session.createQuery(query).getResultList();
            List<ContratoDto> contratosDtos= new ArrayList<>();
            if(contratos.isEmpty()){
                return contratosDtos;
            }
            for(Contrato c:contratos){
                ContratoDto cDto= new ContratoDto(c);
                contratosDtos.add(cDto);
            }
            return contratosDtos;
        }
    }
    //3. Resumen contratos completados
    public List<ResultadoMet3> BuscarContratosCompletos(FiltroContratoCompletado f){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<ResultadoMet3> query= cb.createQuery(ResultadoMet3.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            List<Predicate> filtro= new ArrayList<>();
            filtro.add(cb.equal(contrato.get("estado"), f.getEstado()));
            filtro.add(cb.between(contrato.get("fechaI"),f.getFechaInicio(),f.getFechaFin()));
            Path<Contrato.Tipo> tipo= contrato.get("tipo");
            Expression<Long> cantidad= cb.count(tipo);
            Expression<Integer> finContrato= cb.function("date_format", Integer.class,contrato.get("fechaF"),cb.literal("%Y%m"));
            Expression<Integer> inicioContrato= cb.function("date_format", Integer.class,contrato.get("fechaI"),cb.literal("%Y%m"));
            Expression<Integer> diferencia= cb.function("period_diff", Integer.class,finContrato,inicioContrato);
            Expression<Double> montoTotal= cb.sum(cb.prod(contrato.get("monto"),diferencia.as(Double.class)));
            query.select(cb.construct(ResultadoMet3.class,tipo,cantidad,montoTotal)).where(cb.and(filtro.toArray(new Predicate[0]))).groupBy(tipo);
            return session.createQuery(query).getResultList();
        }
    }
    //4.Contratos no completados
    public List<ResultadoMet4> BuscarContratosNoCompletados(){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<ResultadoMet4> query= cb.createQuery(ResultadoMet4.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            Join<Contrato,Pago> pago= contrato.join("pagos",JoinType.LEFT);
            Predicate filtro= cb.notEqual(contrato.get("estado"), Contrato.Estado.COMPLETED);
            Expression<Integer> finContrato= cb.function("date_format", Integer.class,contrato.get("fechaF"),cb.literal("%Y%m"));
            Expression<Integer> inicioContrato= cb.function("date_format", Integer.class,contrato.get("fechaI"),cb.literal("%Y%m"));
            Expression<Integer> diferencia= cb.function("period_diff", Integer.class,finContrato,inicioContrato);
            Expression<Double> montoTotal= cb.prod(contrato.get("monto"),diferencia.as(Double.class));
            Expression<Double> montoCobrado= cb.coalesce(cb.sum(pago.get("monto")),0.0);
            query.select(cb.construct(ResultadoMet4.class,montoTotal, montoCobrado)).where(filtro).groupBy(contrato.get("id"));
            return session.createQuery(query).getResultList();
        }
    }
}
