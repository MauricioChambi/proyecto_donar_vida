package ar.edu.donaciones.repository;

import ar.edu.donaciones.dto.UserHospitalDto;
import ar.edu.donaciones.model.Hospital;

import java.util.Optional;

public interface HospitalRepository {

    Hospital save(Hospital hospital);

    Optional<Hospital> findById(Long id);

    UserHospitalDto findByUsuarioId(Long id);
}
