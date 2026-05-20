import org.dto.Filtro;
import org.dto.FiltroMetodo3;
import org.dto.Parametro;
import org.dto.Resultado;
import org.hibernate.Session;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.models.Credito;
import org.models.Pago;
import org.service.Logica;
import org.utils.HibernateUtil;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LogicaTest {
    private Logica logica;
    private Session session;
    private Credito c1;
    private Pago p1;

    @BeforeEach
    public void setUp(){
        logica= Logica.getInstance();
        session= HibernateUtil.getSession();
        session.beginTransaction();
        c1 = new Credito("Matias", Credito.Tipo.PERSONAL,1000.00,20, LocalDate.of(2026,1,23),LocalDate.of(2026,6,23));
        p1= new Pago(c1,LocalDate.now(),500);
        session.persist(c1);
        session.flush();
        session.persist(p1);
        session.getTransaction().commit();
    }
    @AfterEach
    void tearDown(){
        if(session!=null && session.isOpen()){
            session.beginTransaction();
            session.createQuery("delete from Pago").executeUpdate();
            session.createQuery("delete from Credito").executeUpdate();
            session.getTransaction().commit();
            session.close();
        }
    }
    @Test
    public void ActualizarCredito_Ok(){
        Parametro p= new Parametro(c1.getId(),5000);
        Resultado resultado= logica.ActualizarInformacion(p);
        assertTrue(resultado.getResultado());
    }
    @Test
    public void ActualizarCreditoIneexistente_Ok(){
        Parametro p= new Parametro(8,5000);
        Resultado resultado= logica.ActualizarInformacion(p);
        assertFalse(resultado.getResultado());
    }
    @Test
    public void BuscarCreditos_Ok(){
        Filtro f= new Filtro("Matias");
        var resultado = logica.BuscarCreditos(f);
        assertEquals(1,resultado.size());
    }
    @Test
    public void BuscarCreditosIneexistente_Ok(){
        Filtro f= new Filtro("Pep");
        var resultado = logica.BuscarCreditos(f);
        assertEquals(0,resultado.size());
    }
    @Test
    public void BuscarCreeditosFinalizados_Ok(){
        FiltroMetodo3 f= new FiltroMetodo3(LocalDate.of(2024,1,1),LocalDate.of(2025,1,1));
        var resultado = logica.ConsultaCreditosFinalizados(f);
        assertEquals(resultado.size(),0);
    }

}
