package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.UserHospitalDto;
import ar.edu.donaciones.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HospitalController {

    private HospitalService hospitalService;

    @Autowired
    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @GetMapping("/hospital/{id}")
    public ResponseEntity<UserHospitalDto> buscarUsuarioById(@PathVariable Long id) {
        UserHospitalDto userHospitalDto = this.hospitalService.obtenerUsuarioId(id);

        if (userHospitalDto != null) {
            return ResponseEntity.ok(userHospitalDto);
        }
        return ResponseEntity.notFound().build();
    }
}
