package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.AlertaRequestDto;
import ar.edu.donaciones.dto.AlertaResponseDto;
import ar.edu.donaciones.dto.DetallesAlertaDto;
import ar.edu.donaciones.exception.AlertaNoEncontradaException;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.enums.EstadoAlerta;

import java.util.List;

public interface AlertaService {
    AlertaResponseDto crearAlerta(AlertaRequestDto alertaRequestDto, String emailHospital);

    Alerta buscarAlerta(Long id);

    DetallesAlertaDto detallesAlerta(Long id);

    List<AlertaResponseDto> allAlertas(String email);

    String cambiarEstadoAlerta(Long id, EstadoAlerta estadoAlerta) throws AlertaNoEncontradaException;
}
