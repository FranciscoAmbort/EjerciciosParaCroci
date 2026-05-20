import org.dto.CrearReservaDto;
import org.dto.Filtro;
import org.dto.FinalizarReservaDto;
import org.hibernate.Session;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.models.Reserva;
import org.models.Vehiculo;
import org.service.Logica;
import org.utils.HibernateUtil;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LogicaTest {
    private Logica l;
    private Vehiculo v1;
    private Vehiculo v2;
    private Reserva r1;
    private Reserva r2;
    Session session;

    @BeforeEach
    public void setUp(){
        session= HibernateUtil.getSession();
        l= Logica.getInstance();
        session.beginTransaction();
        v1= new Vehiculo("FPL378","Peugot","206",100);
        v2= new Vehiculo("PPL378","Peugot","208",1000);
        r1= new Reserva("Gabriel",v1, LocalDate.of(2025,10,10),LocalDate.of(2025,11,10),5000);
        r2=new Reserva("Matias",v2,LocalDate.of(2026,10,10),LocalDate.of(2026,11,10),10000);
        session.persist(v1);
        session.persist(v2);
        session.persist(r1);
        session.persist(r2);
        session.getTransaction().commit();
    }
    @AfterEach
    void tearDown(){
        session.beginTransaction();
        session.createQuery("delete from Reserva").executeUpdate();
        session.createQuery("delete from Vehiculo").executeUpdate();
        session.getTransaction().commit();
        session.close();
    }
    @Test
    public void CrearReserva_Ok(){
        CrearReservaDto crear= new CrearReservaDto("Rosana",v1.getId(),LocalDate.of(2024,10,10),LocalDate.of(2024,11,10));
        var resultado= l.CrearReserva(crear);
        assertTrue(resultado.isSuceso());
    }
    @Test
    public void FinalizarReserva_Ok(){
        FinalizarReservaDto f= new FinalizarReservaDto(r1.getId(),LocalDate.of(2025,11,14));
        var resultado= l.FinalizarReserva(f);
        assertTrue(resultado.isSuceso());

    }
    @Test
    public void BuscarReserva_Ok(){
        Filtro filtro= new Filtro("Gabriel");
        var reservas= l.BuscarReservas(filtro);
        assertEquals(reservas.size(),1);
    }
    @Test
    public void BuscarReservaIneexistente_Ok(){
        Filtro filtro= new Filtro("Pepe");
        var reservas= l.BuscarReservas(filtro);
        assertEquals(reservas.size(),0);
    }
}
