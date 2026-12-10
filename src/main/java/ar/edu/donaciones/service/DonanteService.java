package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.DonantePerfilResponseDto;

public interface DonanteService {
    DonantePerfilResponseDto obtenerDatosDelUsuario(String email);
}
