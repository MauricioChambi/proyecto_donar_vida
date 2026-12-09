package ar.edu.donaciones.dto;

import lombok.Getter;
import lombok.Setter;

public class LoginUsuarioRequestDto {

    @Getter @Setter
    private String email;
    @Getter @Setter
    private String password;
}
