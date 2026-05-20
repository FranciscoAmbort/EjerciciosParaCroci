package org.service;

import jakarta.persistence.criteria.*;
import org.dto.Filtro;
import org.dto.FiltroFecha;
import org.dto.ProductoDto;
import org.hibernate.Session;
import org.models.Categoria;
import org.models.Producto;
import org.utils.HibernateUtil;

import java.util.ArrayList;
import java.util.List;

public class Logica {
    private static Logica instance;
    //Patron Singlenton
    private Logica() {
    }
    public static Logica getInstance() {
        if (instance == null) {
            instance = new Logica();
        }
        return instance;
    }
    //1. Join basico entre producto y categoria
    public List<Object[]> JoinBasicoProdYCategoria(){
        try(Session session=HibernateUtil.getSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Object[]> query = cb.createQuery(Object[].class);
            Root<Producto> producto = query.from(Producto.class);
            Join<Producto, Categoria> categoria = producto.join("categoria");
            query.select(cb.array(producto.get("nombre"), categoria.get("nombre")));
            List<Object[]> resultado = session.createQuery(query).getResultList();
            return resultado;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //2. Left join con filtro
    public List<ProductoDto> LeftJoinDeProducto(){
        List<ProductoDto> productoDtos= new ArrayList<>();
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Object[]> query= cb.createQuery(Object[].class);
            Root<Producto> producto= query.from(Producto.class);
            Join<Producto,Categoria> categoria= producto.join("categoria", JoinType.LEFT);
            query.select(cb.array(producto.get("nombre"),categoria.get("nombre")));
            List<Object[]> resultado = session.createQuery(query).getResultList();
            for(Object[] r:resultado){
                ProductoDto pDto= new ProductoDto();
                pDto.setNombreProducto(r[0].toString());
                if(r[1]==null){
                    pDto.setNombreCategoria("no posee categoria");
                }else{
                    pDto.setNombreCategoria(r[1].toString());
                }
                productoDtos.add(pDto);
            }
            return productoDtos;
        }
    }
    //3. Inner join con filtro de precio
    public List<Object[]> InnerJoinConFiltro(Filtro f){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Object[]> query= cb.createQuery(Object[].class);
            Root<Producto> producto= query.from(Producto.class);
            Join<Producto,Categoria> categoria= producto.join("categoria");
            Predicate filroPrecio= cb.gt(producto.get("precio"),f.getPrecio());
            query.select(cb.array(producto.get("nombre"),producto.get("precio"),categoria.get("nombre"))).where(filroPrecio);
            List<Object[]> resultado= session.createQuery(query).getResultList();
            return resultado;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //4. Categoria con productos
    public List<Object[]> RightJoinCategoriaYProducto(){
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Object[]> query= cb.createQuery(Object[].class);
            Root<Categoria> categoria= query.from(Categoria.class);
            Join<Categoria,Producto> producto= categoria.join("productos",JoinType.LEFT);
            query.select(cb.array(categoria.get("nombre"),producto.get("nombre")));
            return session.createQuery(query).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //5. Join y ordenacion
    public List<Object[]> JoinBasicoYOrdenacion(){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Object[]> query= cb.createQuery(Object[].class);
            Root<Producto> producto = query.from(Producto.class);
            Join<Producto,Categoria> categoria= producto.join("categoria");
            query.select(cb.array(producto.get("nombre"),producto.get("precio"),categoria.get("nombre"))).orderBy(cb.asc(categoria.get("nombre")),cb.desc(producto.get("precio")));
            return session.createQuery(query).getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //6. Consulta productos por rango fechas
    public List<ProductoDto> ConsultaProductosPorFecha(FiltroFecha f){
        List<ProductoDto> productosDtos= new ArrayList<>();
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Producto> query= cb.createQuery(Producto.class);
            Root<Producto> producto= query.from(Producto.class);
            List<Predicate> filtros= new ArrayList<>();
            if(f.getFechaDesde()!=null && f.getFechaHasta()!=null){
                filtros.add(cb.greaterThanOrEqualTo(producto.get("fecha"),f.getFechaDesde()));
                filtros.add(cb.lessThanOrEqualTo(producto.get("fecha"),f.getFechaHasta()));
            }
            query.select(producto).where(cb.and(filtros.toArray(new Predicate[0])));
            List<Producto> productos = session.createQuery(query).getResultList();

            return ConvertirProductoAProductoDto(productos);
        }
    }

    //7. Consulta de stock y precio
    public List<ProductoDto> ConsultaPorPrecioYStock(){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Producto> query= cb.createQuery(Producto.class);
            Root<Producto> producto= query.from(Producto.class);
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.greaterThanOrEqualTo(producto.get("stock"),10));
            filtros.add(cb.lessThanOrEqualTo(producto.get("precio"),50000));
            query.select(producto).where(cb.and((filtros.toArray(new Predicate[0]))));
            List<Producto> productos= session.createQuery(query).getResultList();
            return ConvertirProductoAProductoDto(productos);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //8. Productos Smart y Celulares
    public List<Object[]> ConsultaSmartYCelulares(){
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Object[]> query= cb.createQuery(Object[].class);
            Root<Producto> producto= query.from(Producto.class);
            Join<Producto,Categoria> categoria= producto.join("categoria");
            List<Predicate> filtros= new ArrayList<>();
            filtros.add(cb.like(producto.get("nombre"),"%"+"Smart"+"%"));
            filtros.add(cb.equal(categoria.get("nombre"),"Celulares"));
            query.select(cb.array(producto.get("nombre"),categoria.get("nombre"))).where(filtros.toArray(new Predicate[0]));
            List<Object[]> resultado= session.createQuery(query).getResultList();
            if(resultado.isEmpty()){
                return null;
            }
            return resultado;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //9. Consulta productos precios mayor que el promedio
    public List<ProductoDto> ProductosPrecioMayorAlPromedio(){
        List<ProductoDto> productosDtos= new ArrayList<>();
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Double> queryPromedio= cb.createQuery(Double.class);
            CriteriaQuery<Producto> query= cb.createQuery(Producto.class);
            Root<Producto> producto= query.from(Producto.class);
            Root<Producto> productoPromedio= query.from(Producto.class);
            queryPromedio.select(cb.avg(productoPromedio.get("precio")));
            Double resultadoProm= session.createQuery(queryPromedio).getSingleResult();
            double resultadoConvertido= resultadoProm;
            query.select(producto).where(cb.greaterThanOrEqualTo(producto.get("precio"),resultadoConvertido));
            List<Producto> productos= session.createQuery(query).getResultList();
            if(productos.isEmpty()){
                return productosDtos;
            }
            return ConvertirProductoAProductoDto(productos);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //9. Consulta productos precios mayor que el promedio resulto con Subconsulta
    public List<ProductoDto> ProductosPrecioMayorAlPromedioConSubconsulta(){
        List<ProductoDto> productosDtos= new ArrayList<>();
        try(Session session= HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Producto> query= cb.createQuery(Producto.class);
            Root<Producto> producto= query.from(Producto.class);

            Subquery<Double> subconsulta= query.subquery(Double.class);
            Root<Producto> subProducto= subconsulta.from(Producto.class);
            subconsulta.select(cb.avg(subProducto.get("precio")));

            query.select(producto).where(cb.greaterThanOrEqualTo(producto.get("precio"),subconsulta));
            List<Producto> productos= session.createQuery(query).getResultList();
            return ConvertirProductoAProductoDto(productos);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    //10. Productos bajo stock de electronica
    public List<ProductoDto> ConsultaBajoStockYElectronica(){
        try(Session session=HibernateUtil.getSession()){
            CriteriaBuilder cb= session.getCriteriaBuilder();
            CriteriaQuery<Producto> query= cb.createQuery(Producto.class);
            Root<Producto> producto= query.from(Producto.class);
            List<Predicate> filtros = new ArrayList<>();
            filtros.add(cb.lessThanOrEqualTo(producto.get("stock"),20));
            filtros.add(cb.equal(producto.get("categoria").get("nombre"),"Electronica"));
            query.select(producto).where(cb.and(filtros.toArray(new Predicate[0])));
            List<Producto> productos= session.createQuery(query).getResultList();
            return ConvertirProductoAProductoDto(productos);
        }
    }


    private List<ProductoDto> ConvertirProductoAProductoDto(List<Producto> productos){
        List<ProductoDto> productosDtos= new ArrayList<>();
        if(productos.isEmpty()){
            return productosDtos;
        }
        for (Producto p:productos){
            ProductoDto pDto= new ProductoDto(p.getId(),p.getNombre(),p.getCategoria().getNombre(),p.getPrecio(),p.getStock(),p.getFecha());
            productosDtos.add(pDto);
        }
        return productosDtos;
    }
}
