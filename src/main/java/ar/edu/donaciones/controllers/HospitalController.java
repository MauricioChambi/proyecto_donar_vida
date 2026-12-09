package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.HospitalResponseDto;
import ar.edu.donaciones.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hospital")
public class HospitalController {

    private HospitalService hospitalService;

    @Autowired
    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @GetMapping("/hospital/usuario/{id}")
    public ResponseEntity<HospitalResponseDto> buscarUsuarioById(@PathVariable Long id) {
        HospitalResponseDto userHospitalDto = this.hospitalService.obtenerUsuarioId(id);

        if (userHospitalDto != null) {
            return ResponseEntity.ok(userHospitalDto);
        }
        return ResponseEntity.notFound().build();
    }
}
