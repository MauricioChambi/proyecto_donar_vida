package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.DonanteRequestDto;
import ar.edu.donaciones.dto.DonanteResponseDto;
import ar.edu.donaciones.dto.HospitalRequestDto;
import ar.edu.donaciones.dto.HospitalResponseDto;

public interface RegistroService {
    DonanteResponseDto registrarDonante(DonanteRequestDto registroDonanteDto);

    HospitalResponseDto guardarHospital(HospitalRequestDto registroHospitalDto);

}
