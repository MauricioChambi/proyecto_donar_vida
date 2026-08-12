package ar.edu.donaciones.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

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

    @OneToOne
    @JoinColumn(name = "usuario_id")
    @Getter @Setter
    private Usuario usuario;
}
