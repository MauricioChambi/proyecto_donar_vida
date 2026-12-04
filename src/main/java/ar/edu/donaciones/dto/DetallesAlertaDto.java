package ar.edu.donaciones.dto;

import ar.edu.donaciones.model.enums.EstadoAlerta;
import ar.edu.donaciones.model.enums.TipoSangre;
import ar.edu.donaciones.model.enums.TipoUrgencia;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

public class DetallesAlertaDto {

    @Getter @Setter
    private LocalDate fecha;
    @Getter @Setter
    private LocalTime tiempo;
    @Getter @Setter
    private TipoSangre tipoSangre;
    @Getter @Setter
    private TipoUrgencia tipoUrgencia;
    @Getter @Setter
    private String descripcion;
    @Getter @Setter
    private EstadoAlerta estadoAlerta;

}
