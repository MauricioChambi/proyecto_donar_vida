package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.DetallesAlertaDto;
import ar.edu.donaciones.dto.RegistroAlertaDto;
import ar.edu.donaciones.exception.AlertaNoEncontradaException;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.repository.AlertaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AlertaServiceImpl implements AlertaService{

    private AlertaRepository alertaRepository;

    @Autowired
    public AlertaServiceImpl(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    @Override
    public Alerta crearAlerta(RegistroAlertaDto registroAlertaDto, Hospital hospital) {
        Alerta alerta = new Alerta();

        alerta.setTipoSangre(registroAlertaDto.getTipoSangre());
        alerta.setTipoUrgencia(registroAlertaDto.getTipoUrgencia());
        alerta.setDescripcion(registroAlertaDto.getDescripcion());
        alerta.setFecha(registroAlertaDto.getFecha());
        alerta.setTiempo(registroAlertaDto.getTiempo());

        alerta.setHospital(hospital);

        return alertaRepository.save(alerta);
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

        return detallesAlertaDto;
    }
}
