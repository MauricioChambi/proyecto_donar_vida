package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.DonanteRequestDto;
import ar.edu.donaciones.dto.DonanteResponseDto;
import ar.edu.donaciones.dto.HospitalRequestDto;
import ar.edu.donaciones.dto.HospitalResponseDto;
import ar.edu.donaciones.exception.EmailIncorrectoException;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.repository.DonanteRepository;
import ar.edu.donaciones.repository.HospitalRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RegistroServiceTest {

    RegistroService registroService;
    UsuarioRepository usuarioRepository;
    DonanteRepository donanteRepository;
    HospitalRepository hospitalRepository;
    PasswordEncoder passwordEncoder;

    @BeforeEach
    public void init() {
        this.usuarioRepository = mock(UsuarioRepository.class);
        this.donanteRepository = mock(DonanteRepository.class);
        this.hospitalRepository = mock(HospitalRepository.class);
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.registroService = new RegistroServiceImpl(usuarioRepository, donanteRepository, hospitalRepository, passwordEncoder);
    }

    @Test
    public void unUsuarioSeRegistraComoDonanteSeVaAGuardar() {
        DonanteRequestDto donanteDto = new DonanteRequestDto();
        donanteDto.setEmail("nandodelgado@gmail.com");
        donanteDto.setPassword("1234");
        donanteDto.setNombre("Nando");
        donanteDto.setApellido("Delgado");
        donanteDto.setEdad(30);
        donanteDto.setTelefono("123456");
        donanteDto.setDireccion("Calle 1");

        Usuario usuario = new Usuario();
        usuario.setEmail(donanteDto.getEmail());
        usuario.setPassword(passwordEncoder.encode(donanteDto.getPassword()));

        Donante donante = new Donante();
        donante.setNombre(donanteDto.getNombre());
        donante.setApellido(donanteDto.getApellido());
        donante.setEdad(donanteDto.getEdad());
        donante.setTelefono(donanteDto.getTelefono());
        donante.setDireccion(donanteDto.getDireccion());
        donante.setUsuario(usuario);

        when(this.usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);
        when(this.donanteRepository.save(any(Donante.class))).thenReturn(donante);

        DonanteResponseDto resultado = registroService.registrarDonante(donanteDto);

        assertNotNull(resultado);
        assertEquals("Nando", resultado.getNombre());
        assertEquals("Delgado", resultado.getApellido());
    }

    @Test
    public void dadoQueUnaEmpresaPrivadaSeQuiereRegistrarComoHospital() {
        HospitalRequestDto registroHospitalDto = new HospitalRequestDto();
        registroHospitalDto.setEmail("naldo@hopital");
        registroHospitalDto.setPassword("hospital");
        registroHospitalDto.setNombre("Hospital Central");
        registroHospitalDto.setUbicacion("Calle 2");
        registroHospitalDto.setTelefono("555");

        Usuario usuario = new Usuario();
        usuario.setEmail(registroHospitalDto.getEmail());
        usuario.setPassword(passwordEncoder.encode(registroHospitalDto.getPassword()));
        usuario.setRol("HOSPITAL");

        Hospital hospital = new Hospital();
        hospital.setNombre(registroHospitalDto.getNombre());
        hospital.setUbicacion(registroHospitalDto.getUbicacion());
        hospital.setTelefono(registroHospitalDto.getTelefono());
        hospital.setUsuario(usuario);

        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);
        when(hospitalRepository.save(any(Hospital.class))).thenReturn(hospital);

        HospitalResponseDto resultado = registroService.guardarHospital(registroHospitalDto);

        assertNotNull(resultado);
        assertEquals("Hospital Central", resultado.getNombre());
        assertEquals("HOSPITAL", resultado.getRol());
    }

    @Test
    public void dadoQueUnDonanteSeQuieraRegistrarConGmailEmpresarialLeTiraErrorDeEmailIncorrectoException() {
        DonanteRequestDto registroDonanteDto = new DonanteRequestDto();
        registroDonanteDto.setEmail("hospital@miHospital");
        registroDonanteDto.setPassword("1234");

        assertThrows(EmailIncorrectoException.class, ()
                -> registroService.registrarDonante(registroDonanteDto));
    }
}
