package ar.edu.donaciones.repository;

import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Usuario;

import java.util.Optional;

public interface DonanteRepository {

    Donante save(Donante donante);

    Optional<Donante> findById(Long id);

    Optional<Donante> findByUsuarioId(Long id);

    Usuario buscarEmailExistente(String email);
}
