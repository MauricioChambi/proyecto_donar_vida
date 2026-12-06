package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.UserHospitalDto;
import ar.edu.donaciones.repository.HospitalRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class HospitalServiceImpl implements HospitalService{

    private HospitalRepository hospitalRespository;

    @Autowired
    public HospitalServiceImpl(HospitalRepository hospitalRespository) {
        this.hospitalRespository = hospitalRespository;
    }

    @Override
    public UserHospitalDto obtenerUsuarioId(long idUsuarioHospital) {
        return this.hospitalRespository.findByUsuarioId(idUsuarioHospital);
    }
}
