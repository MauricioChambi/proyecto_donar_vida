package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.PerfilDto;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.service.LoginService;
import ar.edu.donaciones.service.PerfilService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/perfil")
public class PerfilController {

    private LoginService loginService;
    private PerfilService perfilService;

    @Autowired
    public PerfilController(LoginService loginService, PerfilService perfilService) {
        this.loginService = loginService;
        this.perfilService = perfilService;
    }

    @GetMapping("/donante/{idUsuario}")
    public Donante perfilDonante(@PathVariable Long idUsuario, HttpSession session) {
        Donante donante = loginService.buscarDonante(idUsuario);

        session.setAttribute("donante", donante);

        return loginService.buscarDonante(idUsuario);
    }

    @GetMapping("/hospital/{idUsuario}")
    public Hospital perfilHospital(@PathVariable Long idUsuario, HttpSession session) {

        Hospital hospital = loginService.buscarHospital(idUsuario);

        session.setAttribute("hospital", hospital);
        return hospital;
    }

    @PutMapping("/editar-perfil/{idUsuario}")
    public Donante actualizarPerfilDonante(@PathVariable Long idUsuario, @RequestBody PerfilDto perfilDto) {
        return perfilService.editarPerfil(idUsuario, perfilDto);
    }
}
