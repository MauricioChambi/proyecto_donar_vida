package ar.edu.donaciones.repository;

import ar.edu.donaciones.model.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {
}
