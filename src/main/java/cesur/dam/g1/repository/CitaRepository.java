package cesur.dam.g1.repository;

import cesur.dam.g1.models.Cita;
import org.hibernate.SessionFactory;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class CitaRepository implements Repository<Cita, Integer> {

    private final SessionFactory sf;

    public CitaRepository(SessionFactory sf) {
        this.sf = sf;
    }

    @Override
    public Optional<Cita> findById(Integer id) {
        return Optional.ofNullable(sf.getCurrentSession().find(Cita.class, id));
    }

    @Override
    public List<Cita> findAll() {
        return sf.getCurrentSession().createQuery("FROM Cita", Cita.class).getResultList();
    }

    @Override
    public Cita save(Cita cita) {
        if (cita.getId() == null) {
            sf.getCurrentSession().persist(cita);
            return cita;
        }
        return sf.getCurrentSession().merge(cita);
    }

    @Override
    public void delete(Cita cita) {
        sf.getCurrentSession().remove(cita);
    }

    public List<Cita> findImporteMayorQue(BigDecimal importe) {
        return sf.getCurrentSession()
                .createQuery("FROM Cita c WHERE c.importe > :importe ORDER BY c.importe DESC", Cita.class)
                .setParameter("importe", importe)
                .getResultList();
    }
}
