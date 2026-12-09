package ar.edu.donaciones.service;

import ar.edu.donaciones.dto.DonanteRequestDto;
import ar.edu.donaciones.dto.DonanteResponseDto;
import ar.edu.donaciones.dto.HospitalRequestDto;
import ar.edu.donaciones.dto.HospitalResponseDto;
import ar.edu.donaciones.exception.EmailIncorrectoException;
import ar.edu.donaciones.exception.EmailRegistradoException;
import ar.edu.donaciones.model.Donante;
import ar.edu.donaciones.model.Hospital;
import ar.edu.donaciones.model.Usuario;
import ar.edu.donaciones.repository.DonanteRepository;
import ar.edu.donaciones.repository.HospitalRepository;
import ar.edu.donaciones.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RegistroServiceImpl implements RegistroService {

    private final UsuarioRepository usuarioRepository;
    private final DonanteRepository donanteRepository;
    private final HospitalRepository hospitalRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public RegistroServiceImpl(UsuarioRepository usuarioRepository, DonanteRepository donanteRepository,
                               HospitalRepository hospitalRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.donanteRepository = donanteRepository;
        this.hospitalRepository = hospitalRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public DonanteResponseDto registrarDonante(DonanteRequestDto registroDonanteDto) {
        validarEmail(registroDonanteDto.getEmail());

        Usuario usuarioGuardado = guardarUsuarioDonante(registroDonanteDto);
        Donante donanteGuardado = guardarDonante(registroDonanteDto, usuarioGuardado);

        return mapearADonanteResponse(donanteGuardado);
    }

    private void validarEmail(String email) {
        if (!validacionDonante(email)) {
            throw new EmailIncorrectoException("Email invalido");
        }
        if (validarEmailExistente(email)) {
            throw new EmailRegistradoException("Usuario ya registrado con este email");
        }
    }

    private Usuario guardarUsuarioDonante(DonanteRequestDto dto) {
        Usuario usuario = new Usuario();
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        usuario.setRol("DONANTE");
        usuario.setActivo(true);
        return usuarioRepository.save(usuario);
    }

    private Donante guardarDonante(DonanteRequestDto dto, Usuario usuario) {
        Donante donante = new Donante();
        donante.setNombre(dto.getNombre());
        donante.setApellido(dto.getApellido());
        donante.setEdad(dto.getEdad());
        donante.setTelefono(dto.getTelefono());
        donante.setDireccion(dto.getDireccion());
        donante.setUsuario(usuario);
        return donanteRepository.save(donante);
    }

    private DonanteResponseDto mapearADonanteResponse(Donante donante) {
        DonanteResponseDto response = new DonanteResponseDto();
        response.setNombre(donante.getNombre());
        response.setApellido(donante.getApellido());
        response.setTelefono(donante.getTelefono());
        response.setEdad(donante.getEdad());
        response.setDireccion(donante.getDireccion());
        return response;
    }

    public Boolean validacionDonante(String email) {
        String validacion = "^[^@\\s]+@[^@\\s]+\\.com$";
        return email.matches(validacion);
    }

    public Boolean validarEmailExistente(String email) {
        Usuario usuario = this.donanteRepository.buscarEmailExistente(email);

        return usuario != null;
    }

    @Override
    public HospitalResponseDto guardarHospital(HospitalRequestDto registroHospitalDto) {
        Usuario usuarioGuardado = guardarUsuarioHospital(registroHospitalDto);
        Hospital hospitalGuardado = guardarHospitalEntidad(registroHospitalDto, usuarioGuardado);
        return mapearAHospitalResponse(hospitalGuardado);
    }

    private Usuario guardarUsuarioHospital(HospitalRequestDto dto) {
        Usuario usuario = new Usuario();
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        usuario.setRol("HOSPITAL");
        usuario.setActivo(true);
        return usuarioRepository.save(usuario);
    }

    private Hospital guardarHospitalEntidad(HospitalRequestDto dto, Usuario usuario) {
        Hospital hospital = new Hospital();
        hospital.setNombre(dto.getNombre());
        hospital.setUbicacion(dto.getUbicacion());
        hospital.setTelefono(dto.getTelefono());
        hospital.setUsuario(usuario);
        return hospitalRepository.save(hospital);
    }

    private HospitalResponseDto mapearAHospitalResponse(Hospital hospital) {
        HospitalResponseDto response = new HospitalResponseDto();
        response.setNombre(hospital.getNombre());
        response.setUbicacion(hospital.getUbicacion());
        response.setTelefono(hospital.getTelefono());
        response.setRol(hospital.getUsuario().getRol());
        return response;
    }
}
