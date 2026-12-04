package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.DetallesAlertaDto;
import ar.edu.donaciones.dto.RegistroAlertaDto;
import ar.edu.donaciones.exception.AlertaNoEncontradaException;
import ar.edu.donaciones.exception.OpcionInvalidaException;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.enums.EstadoAlerta;
import ar.edu.donaciones.model.enums.TipoSangre;
import ar.edu.donaciones.model.enums.TipoUrgencia;
import ar.edu.donaciones.repository.AlertaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class AlertaServiceImpl implements AlertaService {

    private AlertaRepository alertaRepository;

    @Autowired
    public AlertaServiceImpl(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    @Override
    public Alerta crearAlerta(RegistroAlertaDto registroAlertaDto, Hospital hospital) {
        Alerta alerta = new Alerta();

        if (!validarElTipoDeSangre(registroAlertaDto.getTipoSangre())) {
            throw new OpcionInvalidaException("Opcion invalida");
        }
        if (!validarElTipoDeUrgencia(registroAlertaDto.getTipoUrgencia())) {
            throw new OpcionInvalidaException("Opcion invalida");
        }

        alerta.setTipoSangre(registroAlertaDto.getTipoSangre());
        alerta.setTipoUrgencia(registroAlertaDto.getTipoUrgencia());
        alerta.setDescripcion(registroAlertaDto.getDescripcion());
        alerta.setFecha(registroAlertaDto.getFecha());
        alerta.setTiempo(registroAlertaDto.getTiempo());
        alerta.setEstadoAlerta(EstadoAlerta.PROCESO);
        alerta.setHospital(hospital);

        return alertaRepository.save(alerta);
    }

    public Boolean validarElTipoDeUrgencia(TipoUrgencia tipoUrgencia) {
        switch (tipoUrgencia) {
            case BAJO, MEDIO, URGENTE:
                return true;
            default:
                return null;
        }
    }

    public Boolean validarElTipoDeSangre(TipoSangre tipoSangre) {
        switch (tipoSangre) {
            case A_POSITIVO, A_NEGATIVO, B_POSITIVO, B_NEGATIVO,AB_POSITIVO, AB_NEGATIVO, O_POSITIVO,
                 O_NEGETIVO:
                return true;
            default:
                return false;
        }
    }

    @Override
    public Alerta buscarAlerta(Long id) {
        Alerta alerta = alertaRepository.findById(id)
                .orElseThrow(() -> new AlertaNoEncontradaException("alerta no encontrada"));

        return alerta;
    }

    @Override
    public DetallesAlertaDto detallesAlerta(Alerta alerta) {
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
    public List<Alerta> allAlertas() {
        List<Alerta> listaAlerta = alertaRepository.findAll();

        return listaAlerta;
    }

    @Override
    public Alerta cambiarEstadoAlerta(Long id, EstadoAlerta estadoAlerta) {
        Alerta alerta = buscarAlerta(id);

        alerta.setEstadoAlerta(estadoAlerta);
        return alerta;
    }
}
