package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.RegistroAlertaDto;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.Hospital;

public interface AlertaService {
    Alerta crearAlerta(RegistroAlertaDto registroAlertaDto, Hospital hospital);
}
