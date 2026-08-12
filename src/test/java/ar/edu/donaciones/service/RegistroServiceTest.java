package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.RegistroDonanteDto;
import ar.edu.donaciones.dto.RegistroHospitalDto;
import ar.edu.donaciones.exception.EmailIncorrectoException;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.repository.DonanteRepository;
import ar.edu.donaciones.repository.HospitalRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RegistroServiceTest {

    RegistroService registroService;
    UsuarioRepository usuarioRepository;
    DonanteRepository donanteRepository;
    HospitalRepository hospitalRepository;

    @BeforeEach
    public void init() {
        this.usuarioRepository = mock(UsuarioRepository.class);
        this.donanteRepository = mock(DonanteRepository.class);
        this.hospitalRepository = mock(HospitalRepository.class);
        this.registroService = new RegistroServiceImpl(usuarioRepository, donanteRepository, hospitalRepository);
    }

    @Test
    public void unUsuarioSeRegistraComoDonanteSeVaAGuardar() {
        RegistroDonanteDto donanteDto = new RegistroDonanteDto();
        donanteDto.setEmail("nandodelgado@gmail.com");
        donanteDto.setPassword("1234");

        Usuario usuario = new Usuario();
        usuario.setEmail(donanteDto.getEmail());
        usuario.setPassword(donanteDto.getPassword());

        Donante donante = new Donante();
        when(this.usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);
        when(this.donanteRepository.save(any(Donante.class))).thenReturn(donante);

        donante.setUsuario(usuario);
        Donante resultadoDonante = registroService.registrarDonante(donanteDto);

        assertThat(resultadoDonante.getUsuario(), equalTo(usuario));
    }

    @Test
    public void dadoQueUnaEmpresaPrivadaSeQuiereRegistrarComoHospital() {
        RegistroHospitalDto registroHospitalDto = new RegistroHospitalDto();
        registroHospitalDto.setEmail("naldo@hopital");
        registroHospitalDto.setPassword("hospital");

        Usuario usuario = new Usuario();
        usuario.setEmail(registroHospitalDto.getEmail());
        usuario.setPassword(registroHospitalDto.getPassword());

        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Hospital hospital = new Hospital();

        when(hospitalRepository.save(any(Hospital.class))).thenReturn(hospital);

        Hospital hospital1 = registroService.guardarHospital(registroHospitalDto);

        assertNotNull(hospital1);
    }

    @Test
    public void dadoQueUnDonanteSeQuieraRegistrarConGmailEmpresarialLeTiraErrorDeEmailIncorrectoException() {
        RegistroDonanteDto registroDonanteDto = new RegistroDonanteDto();
        registroDonanteDto.setEmail("hospital@miHospital");
        registroDonanteDto.setPassword("1234");

        Usuario usuario = new Usuario();
        usuario.setEmail(registroDonanteDto.getEmail());
        usuario.setPassword(registroDonanteDto.getPassword());
        usuario.setRol("DONANTE");

        Donante donante = new Donante();
        donante.setUsuario(usuario);

        assertThrows(EmailIncorrectoException.class, ()
                -> registroService.registrarDonante(registroDonanteDto));
    }

}
