package ar.edu.donaciones.dto;

import ar.edu.donaciones.model.enums.TipoSangre;
import ar.edu.donaciones.model.enums.TipoUrgencia;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@NoArgsConstructor
public class AlertaResponseDto {

    @Getter @Setter
    private TipoSangre tipoSangre;
    @Getter @Setter
    private LocalDate fecha;
    @Getter @Setter
    private LocalTime tiempo;
    @Getter @Setter
    private String descripcion;
    @Getter @Setter
    private TipoUrgencia tipoUrgencia;

    @Getter @Setter
    private String nombreHospital;
    @Getter @Setter
    private String ubicacionHospital;
    @Getter @Setter
    private String telefonoHospital;

    public AlertaResponseDto(TipoSangre tipoSangre, LocalDate fecha, LocalTime tiempo, String descripcion,
                             TipoUrgencia tipoUrgencia, String nombreHospital, String ubicacionHospital,
                             String telefonoHospital) {
        this.tipoSangre = tipoSangre;
        this.fecha = fecha;
        this.tiempo = tiempo;
        this.descripcion = descripcion;
        this.tipoUrgencia = tipoUrgencia;
        this.nombreHospital = nombreHospital;
        this.ubicacionHospital = ubicacionHospital;
        this.telefonoHospital = telefonoHospital;
    }

}
