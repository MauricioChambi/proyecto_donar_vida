package ar.edu.donaciones.repository;

import ar.edu.donaciones.dto.UserHospitalDto;
import ar.edu.donaciones.model.Hospital;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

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
    public UserHospitalDto findByUsuarioId(Long id) {
        Hospital hospitales = (Hospital) entityManager
                .createQuery("SELECT h FROM Hospital h WHERE h.usuario.id = :usuarioId", Hospital.class)
                .setParameter("usuarioId", id);

        return new UserHospitalDto(hospitales.getNombre(), hospitales.getUsuario().getRol());
    }
}
