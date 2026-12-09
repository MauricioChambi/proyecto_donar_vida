package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.LoginUsuarioRequestDto;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private LoginService loginService;

    @Autowired
    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/login")
    public Usuario login(@RequestBody LoginUsuarioRequestDto registroUsuarioDto) {
        return loginService.buscarUsuario(registroUsuarioDto);
    }


}
