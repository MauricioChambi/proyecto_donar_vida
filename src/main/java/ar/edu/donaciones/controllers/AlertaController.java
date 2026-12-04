package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.DetallesAlertaDto;
import ar.edu.donaciones.dto.RegistroAlertaDto;
import ar.edu.donaciones.exception.AlertaNoEncontradaException;
import ar.edu.donaciones.model.Alerta;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.enums.EstadoAlerta;
import ar.edu.donaciones.service.AlertaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AlertaController {

    private AlertaService alertaService;

    @Autowired
    public AlertaController(AlertaService alertaService){
        this.alertaService = alertaService;
    }

    @PostMapping("/crear-alerta")
    public Alerta crearAlerta(@RequestBody RegistroAlertaDto registroAlertaDto, HttpSession session) {

        Hospital hospital = (Hospital) session.getAttribute("hospital");

        if (hospital == null) {
            return null;
        }

        return alertaService.crearAlerta(registroAlertaDto, hospital);
    }

    @GetMapping("/all-alertas")
    public List<Alerta> listaAlertas() {
        return alertaService.allAlertas();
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
