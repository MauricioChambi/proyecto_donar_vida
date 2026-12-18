package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.AlertaRequestDto;
import ar.edu.donaciones.dto.AlertaResponseDto;
import ar.edu.donaciones.dto.DetallesAlertaDto;
import ar.edu.donaciones.exception.AlertaNoEncontradaException;
import ar.edu.donaciones.exception.OpcionInvalidaException;
import ar.edu.donaciones.exception.UsuarioNoEncontradoException;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.model.enums.EstadoAlerta;
import ar.edu.donaciones.model.enums.TipoSangre;
import ar.edu.donaciones.model.enums.TipoUrgencia;
import ar.edu.donaciones.repository.AlertaRepository;
import ar.edu.donaciones.repository.HospitalRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AlertaServiceImpl implements AlertaService {

    private final AlertaRepository alertaRepository;
    private final UsuarioRepository usuarioRepository;
    private final HospitalRepository hospitalRepository;

    @Autowired
    public AlertaServiceImpl(AlertaRepository alertaRepository, UsuarioRepository usuarioRepository,
                             HospitalRepository hospitalRepository) {
        this.alertaRepository = alertaRepository;
        this.usuarioRepository = usuarioRepository;
        this.hospitalRepository = hospitalRepository;
    }

    @Override
    public AlertaResponseDto crearAlerta(AlertaRequestDto alertaRequestDto, String emailHospital) {
        validarOpciones(alertaRequestDto);
        Hospital hospital = obtenerHospital(emailHospital);
        Alerta alerta = mapearAEntidad(alertaRequestDto, hospital);
        Alerta alertaGuardada = this.alertaRepository.save(alerta);

        return mapearAResponse(alertaGuardada);
    }

    private void validarOpciones(AlertaRequestDto alertaRequestDto) {
        if (!validarElTipoDeSangre(alertaRequestDto.getTipoSangre())) {
            throw new OpcionInvalidaException("Opcion invalida");
        }
        if (!validarElTipoDeUrgencia(alertaRequestDto.getTipoUrgencia())) {
            throw new OpcionInvalidaException("Opcion invalida");
        }
    }

    private Hospital obtenerHospital(String emailHospital) {
        Usuario usuario = this.usuarioRepository.findByEmail(emailHospital)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado"));

        return this.hospitalRepository.findEntidadByUsuarioId(usuario.getId())
                .orElseThrow(() -> new UsuarioNoEncontradoException("Hospital no encontrado"));
    }

    private Alerta mapearAEntidad(AlertaRequestDto alertaRequestDto, Hospital hospital) {
        Alerta alerta = new Alerta();
        alerta.setTipoSangre(alertaRequestDto.getTipoSangre());
        alerta.setTipoUrgencia(alertaRequestDto.getTipoUrgencia());
        alerta.setDescripcion(alertaRequestDto.getDescripcion());
        alerta.setFecha(alertaRequestDto.getFecha());
        alerta.setTiempo(alertaRequestDto.getTiempo());
        alerta.setEstadoAlerta(EstadoAlerta.PROCESO);
        alerta.setHospital(hospital);
        return alerta;
    }

    private AlertaResponseDto mapearAResponse(Alerta alerta) {
        AlertaResponseDto response = new AlertaResponseDto();
        response.setTipoSangre(alerta.getTipoSangre());
        response.setTipoUrgencia(alerta.getTipoUrgencia());
        response.setDescripcion(alerta.getDescripcion());
        response.setFecha(alerta.getFecha());
        response.setTiempo(alerta.getTiempo());

        if (alerta.getHospital() != null) {
            response.setNombreHospital(alerta.getHospital().getNombre());
            response.setUbicacionHospital(alerta.getHospital().getUbicacion());
            response.setTelefonoHospital(alerta.getHospital().getTelefono());
        }

        return response;
    }

    public boolean validarElTipoDeUrgencia(TipoUrgencia tipoUrgencia) {
        return tipoUrgencia != null;
    }

    public boolean validarElTipoDeSangre(TipoSangre tipoSangre) {
        return tipoSangre != null;
    }

    @Override
    public Alerta buscarAlerta(Long id) {
        return alertaRepository.findById(id)
                .orElseThrow(() -> new AlertaNoEncontradaException("alerta no encontrada"));
    }

    @Override
    public DetallesAlertaDto detallesAlerta(Long id) {
        Alerta alerta = this.buscarAlerta(id);

        DetallesAlertaDto detallesAlertaDto = new DetallesAlertaDto();

        detallesAlertaDto.setFecha(alerta.getFecha());
        detallesAlertaDto.setTiempo(alerta.getTiempo());
        detallesAlertaDto.setDescripcion(alerta.getDescripcion());
        detallesAlertaDto.setTipoUrgencia(alerta.getTipoUrgencia());
        detallesAlertaDto.setTipoSangre(alerta.getTipoSangre());
        detallesAlertaDto.setEstadoAlerta(alerta.getEstadoAlerta());

        return detallesAlertaDto;
    }

    @Override
    public List<AlertaResponseDto> allAlertas(String email) {

        Usuario usuario = this.usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado"));

        Hospital hospital = this.hospitalRepository.findEntidadByUsuarioId(usuario.getId())
                .orElseThrow(() -> new UsuarioNoEncontradoException("Hospital no encontrado"));

        return alertaRepository.findAll(hospital.getId());
    }

    @Override
    public String cambiarEstadoAlerta(Long id, EstadoAlerta estadoAlerta) throws AlertaNoEncontradaException {
        try {
            Alerta alerta = buscarAlerta(id);
            alerta.setEstadoAlerta(estadoAlerta);
            return "ok";
        }catch (AlertaNoEncontradaException e) {
            return e.getMessage();
        }
    }
}
