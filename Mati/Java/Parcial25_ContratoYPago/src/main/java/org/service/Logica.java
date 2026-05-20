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
        if (instance==null){
            instance= new Logica();
        }
        return instance;
    }
    //1. Registrar Pago
    public ResultadoMet1Dto RegistrarPago(RegistrarPagoDto r){
        try(Session session=HibernateUtil.getSession()){
            session.beginTransaction();
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Contrato> query= cb.createQuery(Contrato.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            Predicate filtro= cb.equal(contrato.get("id"),r.getId());
            query.select(contrato).where(filtro);
            List<Contrato> contratos= session.createQuery(query).getResultList();
            if(contratos.isEmpty()){
                return new ResultadoMet1Dto(r.getId(),0.0,null);
            }
            Contrato c= contratos.getFirst();
            Pago p = new Pago(c, LocalDate.now(),r.getMonto());
            c.getPagos().add(p);
            double duracion= ChronoUnit.MONTHS.between(c.getFechaInicio(),c.getFechaFin());;
            double totalEsperado= duracion*c.getTarifa();
            double totalCobrado= c.getPagos().stream().mapToDouble(Pago::getMonto).sum();
            if(totalCobrado>=totalEsperado){
                c.setEstado(Contrato.Estado.CANCELADO);
            }else{
                if(c.getFechaFin().isBefore(LocalDate.now())){
                    c.setEstado(Contrato.Estado.VENCIDO);
                }
            }
            session.persist(p);
            session.persist(c);
            session.getTransaction().commit();
            return new ResultadoMet1Dto(r.getId(),r.getMonto(),c.getEstado());
        }
    }
    //2. Buscar Contratos
    public List<ContratoDto> BuscarContratos(Filtro f){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Contrato> query= cb.createQuery(Contrato.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.like(contrato.get("nombre"),"%"+f.getNombre()+"%"));
            if(f.getTipo()!=null){
                filtros.add(cb.equal(contrato.get("tipo"),f.getTipo()));
            }
            if(f.getFechaI()!=null &&f.getFechaF()!=null){
                filtros.add(cb.between(contrato.get("fechaInicio"),f.getFechaI(),f.getFechaF()));
            }
            if(f.getTarifaDesde()>0 && f.getTarifaHasta()>0){
                filtros.add(cb.between(contrato.get("tarifa"),f.getFechaI(),f.getFechaF()));
            }
            query.select(contrato).where(cb.and(filtros.toArray(new Predicate[0]))).orderBy(cb.desc(contrato.get("fechaI")));
            List<Contrato> contratos= session.createQuery(query).getResultList();
            List<ContratoDto> contratosDto= new ArrayList<>();
            if (contratos.isEmpty()){
                return contratosDto;
            }
            for(Contrato c:contratos){
                ContratoDto cDto= new ContratoDto(c.getId(),c.getNombre(),c.getTipo(),c.getTarifa(),c.getFechaInicio(),c.getFechaFin(),c.getEstado());
                contratosDto.add(cDto);
            }
            return contratosDto;
        }
    }
    //3. Contratos Cancelados
    public List<ResultadoMet3Dto> ContratosCancelados(FiltroFecha f){
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<ResultadoMet3Dto> query= cb.createQuery(ResultadoMet3Dto.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            List<Predicate> filtro= new ArrayList<>();
            filtro.add(cb.between(contrato.get("fechaInicio"),f.getFechaI(),f.getFechaF()));
            filtro.add(cb.equal(contrato.get("estado"), Contrato.Estado.CANCELADO));
            Path<Contrato.Tipo> tipo= contrato.get("tipo");
            Expression<Long> cantidad= cb.count(tipo);
            Expression<Integer> finPeriodo = cb.function(
                    "date_format",
                    Integer.class,
                    contrato.get("fechaFin"),
                    cb.literal("%Y%m")
            );
            Expression<Integer> inicioPeriodo = cb.function(
                    "date_format",
                    Integer.class,
                    contrato.get("fechaInicio"),
                    cb.literal("%Y%m")
            );

            Expression<Integer> monthsDiff = cb.function(
                    "period_diff",
                    Integer.class,
                    finPeriodo,
                    inicioPeriodo
            );
            Expression<Double> duracionTotal = cb.sum(monthsDiff.as(Double.class), 1.0);
            Expression<Double> cantidadCobrada = cb.sum(cb.prod(contrato.get("tarifa"), duracionTotal));
            query.select(cb.construct(ResultadoMet3Dto.class,tipo,cantidad,cantidadCobrada)).where(cb.and(filtro.toArray(new Predicate[0]))).groupBy(tipo);
            return session.createQuery(query).getResultList();
        }
    }
    //4. Contratos Activos o Vencidos
    public List<ResultadoMet4Dto> ContratosActivosOVencidos(){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<ResultadoMet4Dto> query= cb.createQuery(ResultadoMet4Dto.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            Join<Contrato,Pago> pago= contrato.join("pagos",JoinType.LEFT);
            Predicate f= cb.notEqual(contrato.get("estado"), Contrato.Estado.CANCELADO);
            Path<Long> idContrato= contrato.get("id");
            Expression<Integer> finPeriodo = cb.function(
                    "date_format",
                    Integer.class,
                    contrato.get("fechaFin"),
                    cb.literal("%Y%m")
            );
            Expression<Integer> inicioPeriodo = cb.function(
                    "date_format",
                    Integer.class,
                    contrato.get("fechaInicio"),
                    cb.literal("%Y%m")
            );

            Expression<Integer> monthsDiff = cb.function(
                    "period_diff",
                    Integer.class,
                    finPeriodo,
                    inicioPeriodo
            );
            Expression<Double> duracionTotal = cb.sum(monthsDiff.as(Double.class), 1.0);
            Expression<Double> totalEsperado = cb.prod(contrato.get("tarifa"), duracionTotal);
            Expression<Double> totalPagado= cb.coalesce(cb.sum(pago.get("monto")), 0.0);
            query.select(cb.construct(ResultadoMet4Dto.class,idContrato,totalEsperado,totalPagado)).where(f).groupBy(idContrato);
            return session.createQuery(query).getResultList();
        }
    }
}
