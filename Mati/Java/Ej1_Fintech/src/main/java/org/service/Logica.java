package org.service;

import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.*;
import org.dto.*;
import org.hibernate.Session;
import org.models.Credito;
import org.models.Pago;
import org.utils.HibernateUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Logica {

    private static Logica instance;
    public static Logica getInstance(){
        if(instance==null){
            instance= new Logica();
        }
        return instance;
    }
    //1. Actualizar información
    public Resultado ActualizarInformacion(Parametro p){
        Resultado resultado;
        Credito creditoActualizar= null;
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Credito> query= cb.createQuery(Credito.class);
            Root<Credito> credito= query.from(Credito.class);
            Predicate filtro= cb.equal(credito.get("id"),p.getIdCredito());
            query.select(credito).where(filtro);
            try {
                creditoActualizar= session.createQuery(query).getSingleResult();
            } catch (NoResultException e) {
               return new Resultado(false, "no se encontro el credito con el id");
            }
            session.beginTransaction();
            Pago pago= new Pago(creditoActualizar, LocalDate.now(),p.getMonto());
            creditoActualizar.getPagos().add(pago);

           double suma= creditoActualizar.getPagos().stream().mapToDouble(Pago::getMonto).sum();
            double importeTotal= creditoActualizar.getMonto()+(creditoActualizar.getMonto()* creditoActualizar.getIntereses()/100);
            if(suma>=importeTotal){
                creditoActualizar.setEstado(Credito.Estado.PAID);
            }else{
                if(creditoActualizar.getFechaFin().isBefore(LocalDate.now())){
                    creditoActualizar.setEstado(Credito.Estado.OVERDUE);
                }
            }
           session.merge(creditoActualizar);
            session.getTransaction().commit();
            return new Resultado(true,"credito actualizado con exito");
        } catch (RuntimeException e) {
            throw new RuntimeException("Error de conexion"+ e.getMessage());
        }

    }

    //2. Busqueda con filtros opcionales
    public List<CreditoDto> BuscarCreditos(Filtro f){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Credito> query= cb.createQuery(Credito.class);
            Root<Credito> credito= query.from(Credito.class);
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.equal(credito.get("nombre"),f.getNombre()));
            if(f.getTipo()!=null){
                filtros.add(cb.equal(credito.get("tipo"),f.getTipo()));
            }
            if(f.getFechaDesde()!=null){
                filtros.add(cb.greaterThanOrEqualTo(credito.get("fechaInicio"),f.getFechaDesde()));
            }
            if (f.getFechaHasta() != null) {
                filtros.add(cb.lessThanOrEqualTo(credito.get("fechaInicio"),f.getFechaHasta()));
            }
            if(f.getMontoDesde()>0){
                filtros.add(cb.greaterThanOrEqualTo(credito.get("monto"),f.getMontoDesde()));
            }
            if(f.getMontoHasta()>0){
                filtros.add(cb.lessThanOrEqualTo(credito.get("monto"),f.getMontoHasta()));
            }
            query.select(credito).where(cb.and(filtros.toArray(new Predicate[0]))).orderBy(cb.desc(credito.get("fechaInicio")));
            List<Credito> creditos= session.createQuery(query).getResultList();
            List<CreditoDto> creditosDto= new ArrayList<>();
            if(creditos.isEmpty()){
                return creditosDto;
            }
            for (Credito c:creditos){
                CreditoDto cDto= new CreditoDto(c.getId(),c.getNombre(),c.getTipo(),c.getMonto(),c.getIntereses(),c.getFechaInicio(),c.getFechaFin(),c.getEstado());
                cDto.setPagos(CreditoDto.ConvertirLista(c.pagos));
                creditosDto.add(cDto);
            }
            return creditosDto;
        }
    }
    //3. Creditos finalizados en un rango de fechas
    public List<ResultadoDto> ConsultaCreditosFinalizados(FiltroMetodo3 f){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<ResultadoDto> query= cb.createQuery(ResultadoDto.class);
            Root<Credito> credito= query.from(Credito.class);
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.equal(credito.get("estado"),f.getEstado()));
            filtros.add(cb.between(credito.get("fechaInicio"),f.fechaDesde,f.fechaHasta));
            Path<Credito.Tipo> tipo= credito.get("tipo");
            Expression<Long> cantidad= cb.count(tipo);
            Expression<Double> intereses= cb.prod(credito.get("monto"), 0.01).as(Double.class);
            Expression<Double> totalPorFila= cb.sum(credito.get("monto"),intereses);
            Expression<Double> sumaFinal= cb.sum(totalPorFila);
            query.select(cb.construct(ResultadoDto.class,tipo,cantidad,sumaFinal)).where(cb.and(filtros.toArray(new Predicate[0]))).groupBy(tipo);
            return session.createQuery(query).getResultList();
        }
    }

    //4. Creditos no finalizados
    public List<ResultadoMet4Dto> ConsultaCreditosNoFinalizados(){
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<ResultadoMet4Dto> query= cb.createQuery(ResultadoMet4Dto.class);
            Root<Credito> credito= query.from(Credito.class);

            Join<Credito,Pago> pagos= credito.join("pagos",JoinType.LEFT);

            Expression<Double> prestado=cb.sum(credito.get("monto"),cb.prod(credito.get("monto"),0.01)).as(Double.class);
            Expression<Double> pagado= cb.coalesce(cb.sum(pagos.get("monto")),0.0).as(Double.class);

            query.select(cb.construct(ResultadoMet4Dto.class,credito.get("nombre"),prestado,pagado)).where(cb.notEqual(credito.get("estado"), Credito.Estado.PAID)).groupBy(credito.get("id"),credito.get("nombre"));
            return session.createQuery(query).getResultList();
        }
    }
}
