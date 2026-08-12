package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.RegistroUsuarioDto;
import ar.edu.donaciones.exception.UsuarioNoEncontradoException;
import ar.edu.donaciones.exception.UsuarioPasswordException;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.repository.DonanteRepository;
import ar.edu.donaciones.repository.HospitalRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
@Transactional
public class LoginServiceImpl implements LoginService {

    private UsuarioRepository usuarioRepository;
    private DonanteRepository donanteRepository;
    private HospitalRepository hospitalRepository;

    @Autowired
    public LoginServiceImpl(UsuarioRepository usuarioRepository, DonanteRepository donanteRepository, HospitalRepository hospitalRepository) {
        this.usuarioRepository = usuarioRepository;
        this.donanteRepository = donanteRepository;
        this.hospitalRepository = hospitalRepository;
    }

    @Override
    public Usuario buscarUsuario(RegistroUsuarioDto registroUsuarioDto) {
        Usuario usuario = usuarioRepository.findByEmail(registroUsuarioDto.getEmail())
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado"));

        if(!usuario.getPassword().equals(registroUsuarioDto.getPassword())) {
            throw new UsuarioPasswordException("Contraseña incorrecta");
        }

        return usuario;
    }

    @Override
    public Donante buscarDonante(Long idUsuario) {
        Donante donante = donanteRepository.findByUsuarioId(idUsuario)
                .orElseThrow(() -> new UsuarioNoEncontradoException("usuario no encontrado"));

        return donante;
    }

    @Override
    public Hospital buscarHospital(Long idUsuario) {
        Hospital hospital = hospitalRepository.findByUsuarioId(idUsuario)
                .orElseThrow(() -> new UsuarioNoEncontradoException("usuario no encontrado"));

        return hospital;
    }
}
