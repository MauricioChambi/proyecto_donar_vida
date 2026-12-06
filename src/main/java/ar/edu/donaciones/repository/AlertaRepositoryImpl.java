package ar.edu.donaciones.repository;

import ar.edu.donaciones.model.Alerta;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AlertaRepositoryImpl implements AlertaRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Alerta save(Alerta alerta) {
        if (alerta.getId() == null) {
            entityManager.persist(alerta);
            return alerta;
        }
        return entityManager.merge(alerta);
    }

    @Override
    public Optional<Alerta> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Alerta.class, id));
    }

    @Override
    public List<Alerta> findAll() {
        return entityManager
                .createQuery("SELECT a FROM Alerta a", Alerta.class)
                .getResultList();
    }
}
