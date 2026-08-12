package ar.edu.donaciones.dto;

import lombok.Getter;
import lombok.Setter;

public class RegistroHospitalDto {

    @Getter @Setter
    private String email;
    @Getter @Setter
    private String password;
    @Getter @Setter
    private String nombre;
    @Getter @Setter
    private String ubicacion;
    @Getter @Setter
    private String telefono;


}
