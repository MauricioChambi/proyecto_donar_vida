package ar.edu.donaciones.repository;

import ar.edu.donaciones.dto.HospitalResponseDto;
import ar.edu.donaciones.model.Hospital;

import java.util.Optional;

public interface HospitalRepository {

    Hospital save(Hospital hospital);

    Optional<Hospital> findById(Long id);

    Optional<Hospital> findEntidadByUsuarioId(Long id);

    HospitalResponseDto findByUsuarioId(Long id);
}
