package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.AlertaRequestDto;
import ar.edu.donaciones.dto.AlertaResponseDto;
import ar.edu.donaciones.dto.DetallesAlertaDto;
import ar.edu.donaciones.exception.AlertaNoEncontradaException;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.model.enums.EstadoAlerta;
import ar.edu.donaciones.model.enums.TipoSangre;
import ar.edu.donaciones.model.enums.TipoUrgencia;
import ar.edu.donaciones.repository.AlertaRepository;
import ar.edu.donaciones.repository.HospitalRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AlertaServiceTest {

    @InjectMocks
    private AlertaServiceImpl alertaService;

    @Mock
    private AlertaRepository alertaRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private HospitalRepository hospitalRepository;

    @Test
    void dadoQueSeIngresaDatosDeLaAlertaSeCreaUnaAlerta() {
        AlertaRequestDto alertaRequestDto = new AlertaRequestDto();
        alertaRequestDto.setTipoUrgencia(TipoUrgencia.URGENTE);
        alertaRequestDto.setFecha(LocalDate.now());
        alertaRequestDto.setTiempo(LocalTime.now());
        alertaRequestDto.setTipoSangre(TipoSangre.A_POSITIVO);
        alertaRequestDto.setDescripcion("Se necesita donaciones de manera urgente, por favor confirmar asistencia");

        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setEmail("hospital@donaciones.com");
        usuario.setRol("HOSPITAL");

        Hospital hospital = new Hospital();
        hospital.setId(5L);
        hospital.setNombre("Hospital Central");
        hospital.setUbicacion("Calle 2");
        hospital.setTelefono("555");
        hospital.setUsuario(usuario);

        when(this.usuarioRepository.findByEmail(usuario.getEmail())).thenReturn(Optional.of(usuario));
        when(this.hospitalRepository.findEntidadByUsuarioId(usuario.getId())).thenReturn(Optional.of(hospital));
        when(this.alertaRepository.save(any(Alerta.class))).thenAnswer(invocation -> invocation.getArgument(0));

        AlertaResponseDto alertaResponseDto = this.alertaService.crearAlerta(alertaRequestDto, usuario.getEmail());

        assertNotNull(alertaResponseDto);
        assertEquals(TipoSangre.A_POSITIVO, alertaResponseDto.getTipoSangre());
        assertEquals(TipoUrgencia.URGENTE, alertaResponseDto.getTipoUrgencia());
        assertEquals("Hospital Central", alertaResponseDto.getNombreHospital());
        assertEquals("Calle 2", alertaResponseDto.getUbicacionHospital());
        assertEquals("555", alertaResponseDto.getTelefonoHospital());
        verify(this.alertaRepository).save(any(Alerta.class));
    }

    @Test
    void dadoQueElUsuariosHospitalEntreASuPanelVeraTodasLasAlertasCreadas() {
        Usuario usuario = new Usuario();
        usuario.setId(2L);
        usuario.setEmail("hospital@gmail.com");
        Hospital hospital = new Hospital();
        hospital.setId(4L);
        hospital.setUsuario(usuario);

        List<AlertaResponseDto> misAlertasResponse = new ArrayList<>();

        AlertaResponseDto alerta1 = new AlertaResponseDto();
        AlertaResponseDto alerta2 = new AlertaResponseDto();
        AlertaResponseDto alerta3 = new AlertaResponseDto();

        misAlertasResponse.add(alerta1);
        misAlertasResponse.add(alerta2);
        misAlertasResponse.add(alerta3);

        when(this.usuarioRepository.findByEmail(usuario.getEmail())).thenReturn(Optional.of(usuario));
        when(this.hospitalRepository.findEntidadByUsuarioId(usuario.getId())).thenReturn(Optional.of(hospital));
        when(this.alertaRepository.findAll(hospital.getId())).thenReturn(misAlertasResponse);

        List<AlertaResponseDto> alertasRecibidas = this.alertaService.allAlertas(usuario.getEmail());

        assertNotNull(alertasRecibidas);
        assertEquals(3, alertasRecibidas.size());
        assertThat(alertasRecibidas).hasSize(3).contains(alerta3);
    }

    @Test
    void elSistemaHospitalQuiereCambiarElEstadoDeLaAlertaComoFinalizadoSaleError() {
        when(this.alertaRepository.findById(00L)).thenReturn(Optional.empty());
        AlertaNoEncontradaException alerta = assertThrows(AlertaNoEncontradaException.class,
                () -> this.alertaService.buscarAlerta(00L));

        assertEquals("alerta no encontrada", this.alertaService.cambiarEstadoAlerta(00L, null));
    }
}
