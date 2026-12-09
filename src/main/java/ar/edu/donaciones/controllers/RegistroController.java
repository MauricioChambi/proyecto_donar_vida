package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.DonanteResponseDto;
import ar.edu.donaciones.dto.DonanteRequestDto;
import ar.edu.donaciones.dto.HospitalRequestDto;
import ar.edu.donaciones.dto.HospitalResponseDto;
import ar.edu.donaciones.service.RegistroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/registro")
public class RegistroController {

    private RegistroService registroService;

    @Autowired
    public RegistroController(RegistroService registroService) {
        this.registroService = registroService;
    }

    @PostMapping("/donantes")
    public ResponseEntity<DonanteResponseDto> registrarDonante(@RequestBody DonanteRequestDto registroDonanteDto) {
        return ResponseEntity.ok(this.registroService.registrarDonante(registroDonanteDto));
    }

    @PostMapping("/hospitales")
    public ResponseEntity<HospitalResponseDto> registrarHospital(@RequestBody HospitalRequestDto registroHospitalDto) {
        return ResponseEntity.ok(this.registroService.guardarHospital(registroHospitalDto));
    }
}
