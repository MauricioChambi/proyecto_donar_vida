package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.RegistroDonanteDto;
import ar.edu.donaciones.dto.RegistroHospitalDto;
import ar.edu.donaciones.dto.RegistroUsuarioDto;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.service.RegistroService;
import org.springframework.beans.factory.annotation.Autowired;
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
    public Donante registrarDonante(@RequestBody RegistroDonanteDto registroDonanteDto) {
        return registroService.registrarDonante(registroDonanteDto);
    }

    @PostMapping("/hospitales")
    public Hospital registrarHopital(@RequestBody RegistroHospitalDto registroHospitalDto) {
        return registroService.guardarHospital(registroHospitalDto);
    }
}
