package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.DonantePerfilResponseDto;
import ar.edu.donaciones.dto.LoginUsuarioRequestDto;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.model.enums.TipoSangre;
import ar.edu.donaciones.repository.DonanteRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DonanteServiceTest {

    @InjectMocks
    private DonanteServiceImpl donanteServiceImple;

    @Mock
    private DonanteRepository donanteRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Test
    void obtenerDatosDelDonanteAlIngresarASuPerfil() {
        Donante donante = new Donante();
        donante.setId(1L);
        donante.setNombre("nando");
        donante.setApellido("delgado");
        donante.setTipoSangre(TipoSangre.A_NEGATIVO);
        LoginUsuarioRequestDto loginUsuarioRequestDto = new LoginUsuarioRequestDto();
        loginUsuarioRequestDto.setEmail("nando@gmail.com");

        List<Alerta> alertas = List.of(new Alerta(), new Alerta());
        donante.setMisAlertas(alertas);

        Usuario usuario = new Usuario();
        usuario.setId(1L);

        when(this.usuarioRepository.findByEmail(loginUsuarioRequestDto.getEmail()))
                .thenReturn(Optional.of(usuario));
        when(this.donanteRepository.findByUsuarioId(usuario.getId()))
                .thenReturn(Optional.of(donante));

        DonantePerfilResponseDto donanteService = this.donanteServiceImple.obtenerDatosDelUsuario(loginUsuarioRequestDto.getEmail());

        assertNotNull(donanteService);
        verify(this.usuarioRepository).findByEmail(loginUsuarioRequestDto.getEmail());
        verify(this.donanteRepository).findByUsuarioId(usuario.getId());
    }
}
