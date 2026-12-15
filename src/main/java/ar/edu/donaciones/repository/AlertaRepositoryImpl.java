package ar.edu.donaciones.repository;

import ar.edu.donaciones.dto.AlertaResponseDto;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.Hospital;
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
    public List<AlertaResponseDto> findAll(Long idHospital) {
        return entityManager.createQuery(
                        "SELECT new ar.edu.donaciones.dto.AlertaResponseDto(" +
                                "a.tipoSangre, a.fecha, a.tiempo, a.descripcion, a.tipoUrgencia, " +
                                "h.nombre, h.ubicacion, h.telefono) " +
                                "FROM Alerta a JOIN a.hospital h " +
                                "WHERE h.id = :idHospital",
                        AlertaResponseDto.class)
                .setParameter("idHospital", idHospital)
                .getResultList();
    }
}
