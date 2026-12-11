package cesur.dam.g1.repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID> {

    Optional<T> findById(ID id);

    List<T> findAll();

    /**
     * Hace persist si la entidad es nueva (id null) y merge si ya existe.
     */
    T save(T entity);

    void delete(T entity);
}
