package org.service;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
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
            instance=new Logica();
        }
        return instance;
    }
    //1. Registrar Pago
    public ResultadoRegistroDto RegistrarPago(RegistrarPagoDto datos){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Contrato> query= cb.createQuery(Contrato.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            Predicate filtro= cb.equal(contrato.get("id"),datos.getIdCochera());
            query.select(contrato).where(filtro);
            List<Contrato> contratoActualizar= session.createQuery(query).getResultList();
            if(contratoActualizar.isEmpty()){
                return new ResultadoRegistroDto();
            }
            session.beginTransaction();
            Contrato c= contratoActualizar.getFirst();
            Pago p= new Pago(c, LocalDate.now(),datos.getMonto());
            c.getPagos().add(p);
            double duracion= ChronoUnit.MONTHS.between(c.getFechaI(),c.getFechaf())+1;
            double totalEsperado= duracion*c.getTarifa();
            double sumaPagos= c.getPagos().stream().mapToDouble(Pago::getMonto).sum();
            if(sumaPagos>=totalEsperado){
                c.setEstado(Contrato.Estado.CANCELADO);
            }else{
                if(c.getFechaf().isBefore(LocalDate.now())){
                    c.setEstado(Contrato.Estado.VENCIDO);
                }
            }
            session.persist(p);
            session.persist(c);
            session.getTransaction().commit();
            return new ResultadoRegistroDto(c.getId(),sumaPagos,c.getEstado());
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
    //2. Buscar Contrato
    public List<ContratoDto> BuscarContrato(Filtro f){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Contrato> query= cb.createQuery(Contrato.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.equal(contrato.get("nombre"),f.getNombre()));
            if(f.getTipo()!=null){
                filtros.add(cb.equal(contrato.get("tipo"),f.getTipo()));
            }
            if(f.getFechaI()!=null && f.getFechaF()!=null){
                filtros.add(cb.between(contrato.get("fechaI"),f.getFechaI(),f.getFechaF()));
            }
            if(f.getTarifaDesde()!=0 && f.getTarifaHasta() !=0){
                filtros.add(cb.between(contrato.get("tarifa"),f.getTarifaDesde(),f.getTarifaHasta()));
            }
            query.select(contrato).where(cb.and(filtros.toArray(new Predicate[0]))).orderBy(cb.desc(contrato.get("fechaI")));
            List<Contrato> contratos= session.createQuery(query).getResultList();
            List<ContratoDto> contratosDto= new ArrayList<>();
            if(contratos.isEmpty()){
                return contratosDto;
            }
            for (Contrato c:contratos){
                ContratoDto cDto= new ContratoDto(c.getId(),c.getNombre(),c.getTipo(),c.getTarifa(),c.getFechaI(),c.getFechaf(),c.getEstado());
                contratosDto.add(cDto);
            }
            return contratosDto;
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
    //3. Contratos no Cancelados
    public List<ContratoNoCanceladoDto> BuscarContratosNoCancelados(){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Contrato> query= cb.createQuery(Contrato.class);
            Root<Contrato> contrato= query.from(Contrato.class);
            Predicate filtro= cb.notEqual(contrato.get("estado"), Contrato.Estado.CANCELADO);
            query.select(contrato).where(filtro);
            List<Contrato> contratos= session.createQuery(query).getResultList();
            List<ContratoNoCanceladoDto> resultado = new ArrayList<>();
            if(contratos.isEmpty()){
                return resultado;
            }
            for (Contrato c:contratos){
                double duracion=ChronoUnit.MONTHS.between(c.getFechaI(),c.getFechaf())+1;
                double montoEsperado= duracion*c.getTarifa();
                double montoPagado= c.getPagos().stream().mapToDouble(Pago::getMonto).sum();
                double saldo= montoEsperado-montoPagado;
                if(saldo<0){
                    saldo=0;
                }
                resultado.add(new ContratoNoCanceladoDto(montoEsperado,montoPagado,saldo));
            }
            return resultado;
        }
    }
}
