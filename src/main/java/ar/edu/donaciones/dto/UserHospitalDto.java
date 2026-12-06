package ar.edu.donaciones.dto;

import lombok.Getter;
import lombok.Setter;

public class UserHospitalDto {

    @Getter @Setter
    private String nombre;
    @Getter @Setter
    private String rol;

    public UserHospitalDto(String nombre, String rol) {
        this.nombre = nombre;
        this.rol = rol;
    }
}
