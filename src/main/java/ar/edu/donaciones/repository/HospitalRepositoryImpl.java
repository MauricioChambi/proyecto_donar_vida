package ar.edu.donaciones.repository;

import ar.edu.donaciones.dto.HospitalResponseDto;
import ar.edu.donaciones.model.Hospital;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class HospitalRepositoryImpl implements HospitalRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Hospital save(Hospital hospital) {
        if (hospital.getId() == null) {
            entityManager.persist(hospital);
            return hospital;
        }
        return entityManager.merge(hospital);
    }

    @Override
    public Optional<Hospital> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Hospital.class, id));
    }

    @Override
    public Optional<Hospital> findEntidadByUsuarioId(Long id) {
        List<Hospital> hospitales = entityManager
                .createQuery("SELECT h FROM Hospital h WHERE h.usuario.id = :usuarioId", Hospital.class)
                .setParameter("usuarioId", id)
                .getResultList();

        return hospitales.stream().findFirst();
    }

    @Override
    public HospitalResponseDto findByUsuarioId(Long id) {
        List<Hospital> hospitales = entityManager
                .createQuery("SELECT h FROM Hospital h WHERE h.usuario.id = :usuarioId", Hospital.class)
                .setParameter("usuarioId", id)
                .getResultList();

        return hospitales.stream()
                .findFirst()
                .map(h -> new HospitalResponseDto(h.getNombre(), h.getUsuario().getRol()))
                .orElse(null);
    }
}
