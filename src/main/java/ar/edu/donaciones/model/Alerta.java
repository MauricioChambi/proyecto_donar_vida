package ar.edu.donaciones.model;

import ar.edu.donaciones.model.enums.EstadoAlerta;
import ar.edu.donaciones.model.enums.TipoSangre;
import ar.edu.donaciones.model.enums.TipoUrgencia;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "alertas")
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter @Setter
    private Long id;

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
    private EstadoAlerta estadoAlerta;

    @ManyToOne
    @JoinColumn(name = "hospital_id")
    @Getter @Setter
    private Hospital hospital;
}
