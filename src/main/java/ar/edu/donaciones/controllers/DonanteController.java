package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.DonantePerfilResponseDto;
import ar.edu.donaciones.service.DonanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/donante")
public class DonanteController {

    private DonanteService donanteService;

    @Autowired
    public DonanteController(DonanteService donanteService) {
        this.donanteService = donanteService;
    }

    @GetMapping("/")
    public ResponseEntity<DonantePerfilResponseDto> panelDonante(@RequestParam String email) {
          return ResponseEntity.ok(this.donanteService.obtenerDatosDelUsuario(email));
    }
}
