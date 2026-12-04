package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.DetallesAlertaDto;
import ar.edu.donaciones.dto.RegistroAlertaDto;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.enums.EstadoAlerta;

import java.util.List;

public interface AlertaService {
    Alerta crearAlerta(RegistroAlertaDto registroAlertaDto, Hospital hospital);

    Alerta buscarAlerta(Long id);

    DetallesAlertaDto detallesAlerta(Alerta alerta);

    List<Alerta> allAlertas();

    Alerta cambiarEstadoAlerta(Long id, EstadoAlerta estadoAlerta);
}
