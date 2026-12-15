package ar.edu.donaciones.repository;

import ar.edu.donaciones.dto.AlertaResponseDto;
import ar.edu.donaciones.model.Alerta;

import java.util.List;
import java.util.Optional;

public interface AlertaRepository {

    Alerta save(Alerta alerta);

    Optional<Alerta> findById(Long id);

    List<AlertaResponseDto> findAll(Long idHospital);
}
