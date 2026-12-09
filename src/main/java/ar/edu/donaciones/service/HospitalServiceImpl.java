package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.HospitalResponseDto;
import ar.edu.donaciones.repository.HospitalRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class HospitalServiceImpl implements HospitalService {

    private final HospitalRepository hospitalRepository;

    @Autowired
    public HospitalServiceImpl(HospitalRepository hospitalRepository) {
        this.hospitalRepository = hospitalRepository;
    }

    @Override
    public HospitalResponseDto obtenerUsuarioId(long idUsuarioHospital) {
        return this.hospitalRepository.findByUsuarioId(idUsuarioHospital);
    }
}
