package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.RegistroAlertaDto;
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
}
