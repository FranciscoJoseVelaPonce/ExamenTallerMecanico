package cesur.dam.g1.repository;

import cesur.dam.g1.models.Cliente;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Optional;

public class ClienteRepository implements Repository<Cliente, Integer> {

    private final SessionFactory sf;

    public ClienteRepository(SessionFactory sf) {
        this.sf = sf;
    }

    @Override
    public Optional<Cliente> findById(Integer id) {
        return Optional.ofNullable(sf.getCurrentSession().find(Cliente.class, id));
    }

    @Override
    public List<Cliente> findAll() {
        return sf.getCurrentSession().createQuery("FROM Cliente", Cliente.class).getResultList();
    }

    @Override
    public Cliente save(Cliente cliente) {
        if (cliente.getId() == null) {
            sf.getCurrentSession().persist(cliente);
            return cliente;
        }
        return sf.getCurrentSession().merge(cliente);
    }

    @Override
    public void delete(Cliente cliente) {
        sf.getCurrentSession().remove(cliente);
    }

    /**
     * Trae el cliente con todas sus citas en una sola consulta (LEFT JOIN FETCH),
     * así se ven aunque la lista sea LAZY.
     */
    public Optional<Cliente> findFichaCompleta(Integer id) {
        return sf.getCurrentSession()
                .createQuery("FROM Cliente c LEFT JOIN FETCH c.citas WHERE c.id = :id", Cliente.class)
                .setParameter("id", id)
                .uniqueResultOptional();
    }
}
