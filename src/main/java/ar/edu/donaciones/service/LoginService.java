package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.LoginUsuarioRequestDto;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Usuario;

public interface LoginService {
    Usuario buscarUsuario(LoginUsuarioRequestDto registroUsuarioDto);

    Donante buscarDonante(Long id);

}
