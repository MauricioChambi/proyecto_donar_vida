package ar.edu.donaciones.repository;

import ar.edu.donaciones.dto.AlertaResponseDto;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.model.enums.EstadoAlerta;
import ar.edu.donaciones.model.enums.TipoSangre;
import ar.edu.donaciones.model.enums.TipoUrgencia;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Transactional
public class AlertaRepositoryTest {

    @Autowired
    private AlertaRepository alertaRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void obtieneAlertasConDatosDelHospitalEnAlertaResponseDto() {
        Usuario usuario = new Usuario();
        usuario.setEmail("hospital.repo@test.com");
        usuario.setPassword("1234");
        usuario.setRol("HOSPITAL");
        usuario.setActivo(true);
        entityManager.persist(usuario);

        Hospital hospital = new Hospital();
        hospital.setNombre("Hospital Central");
        hospital.setUbicacion("Av. Siempre Viva 123");
        hospital.setTelefono("555-0001");
        hospital.setUsuario(usuario);
        entityManager.persist(hospital);

        Alerta alerta = new Alerta();
        alerta.setTipoSangre(TipoSangre.A_POSITIVO);
        alerta.setFecha(LocalDate.of(2026, 12, 15));
        alerta.setTiempo(LocalTime.of(10, 30));
        alerta.setDescripcion("Se necesitan donantes urgentes");
        alerta.setTipoUrgencia(TipoUrgencia.URGENTE);
        alerta.setEstadoAlerta(EstadoAlerta.PROCESO);
        alerta.setHospital(hospital);
        entityManager.persist(alerta);

        Alerta alerta2 = new Alerta();
        alerta2.setTipoSangre(TipoSangre.O_NEGETIVO);
        alerta2.setFecha(LocalDate.of(2026, 12, 16));
        alerta2.setTiempo(LocalTime.of(9, 0));
        alerta2.setDescripcion("Donacion programada");
        alerta2.setTipoUrgencia(TipoUrgencia.MEDIO);
        alerta2.setEstadoAlerta(EstadoAlerta.PROCESO);
        alerta2.setHospital(hospital);
        entityManager.persist(alerta2);

        entityManager.flush();
        entityManager.clear();

        List<AlertaResponseDto> alertas = alertaRepository.findAll(hospital.getId());

        assertNotNull(alertas);
        assertEquals(2, alertas.size());

        AlertaResponseDto respuesta = alertas.stream()
                .filter(a -> a.getDescripcion().equals("Se necesitan donantes urgentes"))
                .findFirst()
                .orElseThrow();

        assertEquals(TipoSangre.A_POSITIVO, respuesta.getTipoSangre());
        assertEquals(LocalDate.of(2026, 12, 15), respuesta.getFecha());
        assertEquals(LocalTime.of(10, 30), respuesta.getTiempo());
        assertEquals(TipoUrgencia.URGENTE, respuesta.getTipoUrgencia());
        assertEquals("Hospital Central", respuesta.getNombreHospital());
        assertEquals("Av. Siempre Viva 123", respuesta.getUbicacionHospital());
        assertEquals("555-0001", respuesta.getTelefonoHospital());
    }
}
