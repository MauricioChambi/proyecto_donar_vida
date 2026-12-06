package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.UserHospitalDto;
import org.jspecify.annotations.Nullable;

public interface HospitalService {
    UserHospitalDto obtenerUsuarioId(long l);
}
