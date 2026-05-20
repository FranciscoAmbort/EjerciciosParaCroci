import org.dto.AsignarDonacionDto;
import org.dto.RegistrarDonacionDto;
import org.dto.Resultado;
import org.hibernate.Session;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.models.AsignacionDonacion;
import org.models.Donacion;
import org.service.Logica;
import org.utils.HibernateUtil;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LogicaTest {
    private Logica logica;
    private Donacion d1;
    private Donacion d2;
    private AsignacionDonacion a1;
    private Session session;

    @BeforeEach
    public void setUp(){
        logica= new Logica();
        session= HibernateUtil.getSession();
        session.beginTransaction();
        d1= new Donacion("matias", Donacion.Tipo.INDIVIDUAL,1000, LocalDate.of(2026,1,10),"Alimentacion");
        d2= new Donacion("municipalidad", Donacion.Tipo.COMPANY,2000,LocalDate.now(),"Alimentacion");
        a1= new AsignacionDonacion(d1, "para alimentos no perecederos",LocalDate.now());
        session.persist(d1);
        session.persist(d2);
        session.persist(a1);
        session.getTransaction().commit();
    }
    @AfterEach
    void tearDown(){
        if(session!=null && session.isOpen()){
            session.beginTransaction();
            session.createQuery("delete from AsignacionDonacion").executeUpdate();
            session.createQuery("delete from Donacion").executeUpdate();
            session.getTransaction().commit();
            session.close();
        }
    }

    @Test
    public void RegistrarDonacion_OK(){
        RegistrarDonacionDto registro= new RegistrarDonacionDto("Carlos", Donacion.Tipo.INDIVIDUAL,500,LocalDate.of(2026,1,12),"Salud");
        Resultado resultado = logica.RegistrarDonacion(registro);
        assertTrue(resultado.getResultado());
    }
    @Test
    public void RegistrarDonacionDatosIncorrectos_OK(){
        RegistrarDonacionDto registro= new RegistrarDonacionDto("Carlos", Donacion.Tipo.INDIVIDUAL,-500,LocalDate.of(2026,1,12),"Salud");
        Resultado resultado = logica.RegistrarDonacion(registro);
        assertFalse(resultado.getResultado());
    }
    @Test
    public void AsignarDonacion_Ok(){
        AsignarDonacionDto asignar= new AsignarDonacionDto(d2.getId(),LocalDate.now(),"alimentos nuevos perecederos");
        Resultado resultado= logica.AsignarDonacion(asignar);
        assertTrue(resultado.getResultado());
    }
    @Test
    public void AsignarDonacionIneexistente_Ok(){
        AsignarDonacionDto asignar= new AsignarDonacionDto(20,LocalDate.now(),"alimentos nuevos perecederos");
        Resultado resultado= logica.AsignarDonacion(asignar);
        assertFalse(resultado.getResultado());
    }
    @Test
    public void TotalRecaudadoPorTipo(){
        var resultado = logica.ConsultaPorTipo();
        assertEquals(resultado.getFirst().getMontoTotal(),2000);
        assertEquals(resultado.getFirst().getTipo(), Donacion.Tipo.COMPANY);
    }
    @Test
    public void TotalRecaudadoPorCategoria(){
        var resultado = logica.ConsultaPorCatYEstado();
        assertEquals(resultado.getFirst().getTotal(),3000);
    }
}
