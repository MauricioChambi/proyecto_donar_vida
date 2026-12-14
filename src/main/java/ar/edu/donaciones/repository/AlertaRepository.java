package ar.edu.donaciones.repository;

import ar.edu.donaciones.model.Alerta;

import java.util.List;
import java.util.Optional;

public interface AlertaRepository {

    Alerta save(Alerta alerta);

    Optional<Alerta> findById(Long id);

    List<Alerta> findAll(Long idHospital);
}
