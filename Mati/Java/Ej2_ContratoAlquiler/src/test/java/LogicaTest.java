import org.dto.*;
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
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LogicaTest {
    private Logica l;
    private Session session;
    private Contrato c1;
    private Pago p1;

    @BeforeEach
    public void setUp(){
        session= HibernateUtil.getSession();
        session.beginTransaction();
        l= Logica.getInstance();
        c1= new Contrato("matias", Contrato.Tipo.HOUSE,1000,LocalDate.of(2025,1,1), LocalDate.of(2025,6,1));
        p1= new Pago(c1,LocalDate.of(2025,2,2),500);
        c1.getPagos().add(p1);
        session.persist(p1);
        session.persist(c1);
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
    public void RegistrarPago_OK(){
        RegistrarPagoDto registrar= new RegistrarPagoDto(c1.getId(),100);
        Resultado resultado= l.RegistrarPago(registrar);
        assertTrue(resultado.isSuceso());
    }
    @Test
    public void BuscarContratoConFiltro_Ok(){
        FiltroOpcional f= new FiltroOpcional("matias");
        List<ContratoDto> contratos= l.BuscarContratosConFiltros(f);
        assertEquals(contratos.size(),1);
    }

}
