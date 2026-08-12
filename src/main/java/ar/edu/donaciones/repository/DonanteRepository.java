package ar.edu.donaciones.repository;

import ar.edu.donaciones.model.Donante;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DonanteRepository extends JpaRepository<Donante, Long> {

    Optional<Donante> findByUsuarioId(Long id);
}
