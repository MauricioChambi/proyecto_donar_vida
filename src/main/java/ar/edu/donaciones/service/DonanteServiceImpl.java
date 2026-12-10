package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.DonantePerfilResponseDto;
import ar.edu.donaciones.exception.EmailIncorrectoException;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.repository.DonanteRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class DonanteServiceImpl implements DonanteService {

    private final DonanteRepository donanteRepository;
    private final UsuarioRepository usuarioRepository;

    @Autowired
    public DonanteServiceImpl(DonanteRepository donanteRepository, UsuarioRepository usuarioRepository) {
        this.donanteRepository = donanteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public DonantePerfilResponseDto obtenerDatosDelUsuario(String email) {
        Usuario usuario = this.usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new EmailIncorrectoException("Email Invalido"));
        Donante donante = this.donanteRepository.findByUsuarioId(usuario.getId())
                .orElseThrow(() -> new EmailIncorrectoException("Email Invalido"));

        return new DonantePerfilResponseDto(donante.getNombre(), donante.getApellido(), donante.getMisAlertas());
    }
}
