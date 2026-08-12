package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.RegistroUsuarioDto;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.Usuario;

public interface LoginService {
    Usuario buscarUsuario(RegistroUsuarioDto registroUsuarioDto);

    Donante buscarDonante(Long id);

    Hospital buscarHospital(Long idUsuario);
}
