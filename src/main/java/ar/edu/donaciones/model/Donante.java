package ar.edu.donaciones.model;

import ar.edu.donaciones.model.enums.TipoSangre;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "donantes")
public class Donante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter @Setter
    private Long id;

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
    @Getter @Setter
    private TipoSangre tipoSangre;

    @ManyToMany
    @JoinTable(
            name = "donante_alertas",
            joinColumns = @JoinColumn(name = "donante_id"),
            inverseJoinColumns = @JoinColumn(name = "alerta_id")
    )
    @Getter @Setter
    private List<Alerta> misAlertas = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "usuario_id")
    @Getter @Setter
    private Usuario usuario;
}
