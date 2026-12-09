package ar.edu.donaciones.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class DonanteResponseDto {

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
