package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.RegistroDonanteDto;
import ar.edu.donaciones.dto.RegistroHospitalDto;
import ar.edu.donaciones.exception.EmailIncorrectoException;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.repository.DonanteRepository;
import ar.edu.donaciones.repository.HospitalRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RegistroServiceImpl implements RegistroService {

    private final UsuarioRepository usuarioRepository;
    private final DonanteRepository donanteRepository;
    private final HospitalRepository hospitalRepository;

    @Autowired
    public RegistroServiceImpl(UsuarioRepository usuarioRepository, DonanteRepository donanteRepository, HospitalRepository hospitalRepository ) {
        this.usuarioRepository = usuarioRepository;
        this.donanteRepository = donanteRepository;
        this.hospitalRepository = hospitalRepository;
    }

    @Override
    public Donante registrarDonante(RegistroDonanteDto registroDonanteDto) {

        if (!validacionDonante(registroDonanteDto.getEmail())) {
            throw new EmailIncorrectoException("Email invalido");
        }

        Usuario usuario = new Usuario();
        usuario.setEmail(registroDonanteDto.getEmail());
        usuario.setPassword(registroDonanteDto.getPassword());
        usuario.setRol("DONANTE");

        Donante donante = new Donante();
        donante.setNombre(registroDonanteDto.getNombre());
        donante.setApellido(registroDonanteDto.getApellido());
        donante.setEdad(registroDonanteDto.getEdad());
        donante.setTelefono(registroDonanteDto.getTelefono());
        donante.setDireccion(registroDonanteDto.getDireccion());


        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        donante.setUsuario(usuarioGuardado);

        return donanteRepository.save(donante);
    }

    public Boolean validacionDonante(String email) {
        String validacion = "^[^@\\s]+@[^@\\s]+\\.com$";
        return email.matches(validacion);
    }

    @Override
    public Hospital guardarHospital(RegistroHospitalDto registroHospitalDto) {
        Usuario usuario = new Usuario();
        usuario.setEmail(registroHospitalDto.getEmail());
        usuario.setPassword(registroHospitalDto.getPassword());
        usuario.setRol("HOSPITAL");

        usuarioRepository.save(usuario);

        Hospital hospital = new Hospital();
        hospital.setNombre(registroHospitalDto.getNombre());
        hospital.setUbicacion(registroHospitalDto.getUbicacion());
        hospital.setTelefono(registroHospitalDto.getTelefono());
        hospital.setUsuario(usuario);

        return this.hospitalRepository.save(hospital);
    }
}
