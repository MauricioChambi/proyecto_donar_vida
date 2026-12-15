package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.AlertaRequestDto;
import ar.edu.donaciones.dto.AlertaResponseDto;
import ar.edu.donaciones.dto.DetallesAlertaDto;
import ar.edu.donaciones.exception.AlertaNoEncontradaException;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.enums.EstadoAlerta;
import ar.edu.donaciones.service.AlertaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/alerta")
public class AlertaController {

    private AlertaService alertaService;

    @Autowired
    public AlertaController(AlertaService alertaService){
        this.alertaService = alertaService;
    }

    @PostMapping("/crear-alerta")
    public ResponseEntity<AlertaResponseDto> crearAlerta(@RequestBody AlertaRequestDto alertaRequestDto, Principal principal) {
        return ResponseEntity.ok(this.alertaService.crearAlerta(alertaRequestDto, principal.getName()));
    }

    @GetMapping("/obtener-alertas")
    public ResponseEntity<List<AlertaResponseDto>> listaAlertas(Principal principal) {
        return ResponseEntity.ok(this.alertaService.allAlertas(principal.getName()));
    }

    @GetMapping("/detalle-alerta")
    public DetallesAlertaDto detallesAlerta(@RequestParam Long id) {
        try {
            Alerta alerta = alertaService.buscarAlerta(id);
            return alertaService.detallesAlerta(alerta);
        } catch (AlertaNoEncontradaException e) {
            return null;
        }
    }

    @PutMapping("/estado-alerta")
    public Alerta alertaFinalizada(@RequestParam Long id, @RequestParam EstadoAlerta estadoAlerta){
        return alertaService.cambiarEstadoAlerta(id, estadoAlerta);
    }
}
