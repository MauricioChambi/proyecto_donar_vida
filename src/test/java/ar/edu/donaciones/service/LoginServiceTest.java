package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.RegistroUsuarioDto;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.repository.DonanteRepository;
import ar.edu.donaciones.repository.HospitalRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class LoginServiceTest {

    private UsuarioRepository usuarioRepository;
    private LoginService loginService;
    private DonanteRepository donanteRepository;
    private HospitalRepository hospitalRepository;

    @BeforeEach
    public void init() {
        this.usuarioRepository = mock(UsuarioRepository.class);
        this.donanteRepository = mock(DonanteRepository.class);
        this.hospitalRepository = mock(HospitalRepository.class);
        this.loginService = new LoginServiceImpl(this.usuarioRepository, this.donanteRepository, this.hospitalRepository);
    }

    @Test
    public void dadoQueUnUsuarioRegistradoQuiereIniciarSessionLeDevuelveElUsuarioYaRegistrado() {
        RegistroUsuarioDto registroUsuarioDto = new RegistroUsuarioDto();
        registroUsuarioDto.setEmail("nandodelgado@gmail.com");
        registroUsuarioDto.setPassword("villaluzuriaga");

        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setEmail(registroUsuarioDto.getEmail());
        usuario.setPassword(registroUsuarioDto.getPassword());

        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);
        when(usuarioRepository.findByEmail(registroUsuarioDto.getEmail())).thenReturn(Optional.of(usuario));

        Usuario usuarioEncontrado = loginService.buscarUsuario(registroUsuarioDto);

        assertNotNull(usuarioEncontrado);
    }

    @Test
    public void dadoQueElUsuarioSeLogioDevuelveUnUsuarioDeTipoDonante() {
        RegistroUsuarioDto registroUsuarioDto = new RegistroUsuarioDto();
        registroUsuarioDto.setEmail("nando@gmail.com");

        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setEmail(registroUsuarioDto.getEmail());
        Donante donante = new Donante();
        donante.setId(1L);
        donante.setUsuario(usuario);

        when(donanteRepository.findByUsuarioId(1L)).thenReturn(Optional.of(donante));

        Donante donanteEncontrado = loginService.buscarDonante(usuario.getId());

        assertNotNull(donanteEncontrado);
    }
}
