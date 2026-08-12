package ar.edu.donaciones.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "hospitales")
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    @Setter
    private Long id;

    @Getter @Setter
    private String nombre;
    @Getter @Setter
    private String ubicacion;
    @Getter @Setter
    private String telefono;

    @OneToOne
    @JoinColumn(name = "usuario_id")
    @Getter @Setter
    private Usuario usuario;
}
