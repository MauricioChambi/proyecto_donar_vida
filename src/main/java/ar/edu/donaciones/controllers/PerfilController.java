package ar.edu.donaciones.controllers;

import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.service.LoginService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/perfil")
public class PerfilController {

    private LoginService loginService;

    @Autowired
    public PerfilController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/donante/{idUsuario}")
    public Donante perfilDonante(@PathVariable Long idUsuario) {
        return loginService.buscarDonante(idUsuario);
    }

    @GetMapping("/hospital/{idUsuario}")
    public Hospital perfilHospital(@PathVariable Long idUsuario, HttpSession session) {

        Hospital hospital = loginService.buscarHospital(idUsuario);

        session.setAttribute("hospital", hospital);
        return hospital;
    }
}
