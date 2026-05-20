import org.dto.ContratoDto;
import org.dto.ContratoNoCanceladoDto;
import org.dto.Filtro;
import org.dto.RegistrarPagoDto;
import org.hibernate.Session;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.models.Contrato;
import org.models.Pago;
import org.service.Logica;
import org.utils.HibernateUtil;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LogicaTest {
    private Logica logica;
    private Session session;
    private Contrato c1;
    private Pago p1;

    @BeforeEach
    public void setUp(){
        logica= Logica.getInstance();
        session= HibernateUtil.getSession();
        session.beginTransaction();
        c1= new Contrato("matias", Contrato.Tipo.CUBIERTA,1000, LocalDate.of(2025,1,1),LocalDate.of(2027,1,1));
        p1= new Pago(c1,LocalDate.of(2025,10,1),300);
        c1.getPagos().add(p1);
        session.persist(c1);
        session.persist(p1);
        session.getTransaction().commit();
    }
    @AfterEach
    void tearDown(){
        if(session!=null && session.isOpen()){
            session.beginTransaction();
            session.createQuery("delete from Pago").executeUpdate();
            session.createQuery("delete from Contrato").executeUpdate();
            session.getTransaction().commit();
            session.close();
        }
    }
    @Test
    public void RegistrarPago_Ok(){
        RegistrarPagoDto r= new RegistrarPagoDto(c1.getId(),700);
        var resultado = logica.RegistrarPago(r);
        assertEquals(resultado.getMontoPagadoTotal(),1000);
    }
    @Test
    public void BuscarContrato_Ok(){
        Filtro f= new Filtro("matias");
        List<ContratoDto> contratos= logica.BuscarContrato(f);
        assertEquals(contratos.size(),1);
    }
    @Test
    public void BuscarContratosNoCancelados_Ok(){
        List<ContratoNoCanceladoDto> contratos= logica.BuscarContratosNoCancelados();
        assertEquals(contratos.size(),1);
    }
}
