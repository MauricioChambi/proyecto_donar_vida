package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.LoginUsuarioRequestDto;
import ar.edu.donaciones.exception.UsuarioNoEncontradoException;
import ar.edu.donaciones.exception.UsuarioPasswordException;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.repository.DonanteRepository;
import ar.edu.donaciones.repository.HospitalRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@Transactional
public class LoginServiceImpl implements LoginService {

    private UsuarioRepository usuarioRepository;
    private DonanteRepository donanteRepository;
    private HospitalRepository hospitalRepository;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public LoginServiceImpl(UsuarioRepository usuarioRepository, DonanteRepository donanteRepository,
                            HospitalRepository hospitalRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.donanteRepository = donanteRepository;
        this.hospitalRepository = hospitalRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Usuario buscarUsuario(LoginUsuarioRequestDto registroUsuarioDto) {
        Usuario usuario = usuarioRepository.findByEmail(registroUsuarioDto.getEmail())
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado"));

        if (!passwordEncoder.matches(registroUsuarioDto.getPassword(), usuario.getPassword())) {
            throw new UsuarioPasswordException("Contrasena incorrecta");
        }

        return usuario;
    }

    @Override
    public Donante buscarDonante(Long idUsuario) {
        Donante donante = donanteRepository.findByUsuarioId(idUsuario)
                .orElseThrow(() -> new UsuarioNoEncontradoException("usuario no encontrado"));

        return donante;
    }

}
