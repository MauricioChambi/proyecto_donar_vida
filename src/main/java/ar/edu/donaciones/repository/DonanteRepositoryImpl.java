package ar.edu.donaciones.repository;

import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DonanteRepositoryImpl implements DonanteRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Donante save(Donante donante) {
        if (donante.getId() == null) {
            entityManager.persist(donante);
            return donante;
        }
        return entityManager.merge(donante);
    }

    @Override
    public Optional<Donante> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Donante.class, id));
    }

    @Override
    public Optional<Donante> findByUsuarioId(Long id) {
        List<Donante> donantes = entityManager
                .createQuery("SELECT d FROM Donante d WHERE d.usuario.id = :usuarioId", Donante.class)
                .setParameter("usuarioId", id)
                .getResultList();
        return donantes.stream().findFirst();
    }

    @Override
    public Usuario buscarEmailExistente(String email) {
        return (Usuario) entityManager.createQuery("SELECT 1 FROM Donante WHERE email = :usuarioEmail", Usuario.class)
                .setParameter("usuarioEmail", email);
    }
}
