package ar.edu.donaciones.dto;

import lombok.Getter;
import lombok.Setter;

public class RegistroDonanteDto {

    @Getter @Setter
    private String email;
    @Getter @Setter
    private String password;
    @Getter @Setter
    private String nombre;
    @Getter @Setter
    private String apellido;
    @Getter @Setter
    private Integer edad;
    @Getter @Setter
    private String telefono;
    @Getter @Setter
    private String direccion;
}
