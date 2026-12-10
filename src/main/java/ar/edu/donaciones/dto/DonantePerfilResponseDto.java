package ar.edu.donaciones.dto;

import ar.edu.donaciones.model.Alerta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
public class DonantePerfilResponseDto {

    @Getter @Setter
    private String nombre;
    @Getter @Setter
    private String apellido;
    @Getter @Setter
    private List<Alerta> alertas;
}
