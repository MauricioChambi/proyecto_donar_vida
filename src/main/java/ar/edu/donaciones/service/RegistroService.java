package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.RegistroDonanteDto;
import ar.edu.donaciones.dto.RegistroHospitalDto;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Hospital;

public interface RegistroService {
    Donante registrarDonante(RegistroDonanteDto registroDonanteDto);

    Hospital guardarHospital(RegistroHospitalDto registroHospitalDto);

}
