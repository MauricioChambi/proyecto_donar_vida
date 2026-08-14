package ar.edu.donaciones.service;
import ar.edu.donaciones.dto.PerfilDto;
import ar.edu.donaciones.model.Donante;

public interface PerfilService {
    Donante editarPerfil(Long idUsuario, PerfilDto perfilDto);
}
