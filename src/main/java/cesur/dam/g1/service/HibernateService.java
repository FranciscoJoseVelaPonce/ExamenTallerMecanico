package cesur.dam.g1.service;

import cesur.dam.g1.SessionFactoryProvider;
import cesur.dam.g1.models.Cita;
import cesur.dam.g1.models.Cliente;
import cesur.dam.g1.repository.CitaRepository;
import cesur.dam.g1.repository.ClienteRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.util.List;

public class HibernateService {

    private final SessionFactory sf;
    private final ClienteRepository clienteRepo;
    private final CitaRepository citaRepo;

    public HibernateService() {
        this.sf = SessionFactoryProvider.getSessionFactory();
        this.clienteRepo = new ClienteRepository(sf);
        this.citaRepo = new CitaRepository(sf);
    }

    /**
     * H6. Guarda un cliente nuevo con sus citas en una sola operación.
     * Como citas tiene cascade PERSIST, al guardar el cliente se guardan también sus citas.
     *
     * @param cliente cliente con sus citas añadidas con añadirCita
     * @return el cliente guardado, ya con su id
     */
    public Cliente guardarClienteConCitas(Cliente cliente) {
        Session session = sf.getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            Cliente guardado = clienteRepo.save(cliente);
            tx.commit();
            return guardado;
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    public String buscarFichaCompleta(Integer idCliente) {
        Session session = sf.getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            var opt = clienteRepo.findFichaCompleta(idCliente);
            String msg;
            if (opt.isEmpty()) msg = "Cliente no existe";
            else msg = "Ficha : " + opt.get();
            tx.commit();
            return msg;
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }
}
