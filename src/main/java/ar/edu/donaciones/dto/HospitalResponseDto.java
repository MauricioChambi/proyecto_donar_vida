package ar.edu.donaciones.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
public class HospitalResponseDto {

    @Getter @Setter
    private String nombre;
    @Getter @Setter
    private String ubicacion;
    @Getter @Setter
    private String telefono;
    @Getter @Setter
    private String rol;

    public HospitalResponseDto(String nombre, String rol) {
        this.nombre = nombre;
        this.rol = rol;
    }
}
