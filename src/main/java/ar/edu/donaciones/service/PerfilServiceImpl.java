package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.PerfilDto;
import ar.edu.donaciones.exception.UsuarioNoEncontradoException;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.repository.DonanteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class PerfilServiceImpl  implements  PerfilService{

    private DonanteRepository donanteRepository;

    @Autowired
    public PerfilServiceImpl(DonanteRepository donanteRepository) {
        this.donanteRepository = donanteRepository;
    }

    @Override
    public Donante editarPerfil(Long idUsuario, PerfilDto perfilDto) {
        Donante donante = donanteRepository.findByUsuarioId(idUsuario)
                .orElseThrow(() -> new UsuarioNoEncontradoException("usuario no encontrado"));

        donante.setTelefono(perfilDto.getTelefono());
        donante.setDireccion(perfilDto.getDireccion());

        return donanteRepository.save(donante);
    }
}
