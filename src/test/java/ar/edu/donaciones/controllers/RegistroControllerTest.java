package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.DonanteRequestDto;
import ar.edu.donaciones.exception.EmailRegistradoException;
import ar.edu.donaciones.service.RegistroService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RegistroController.class)
public class RegistroControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private RegistroService registroService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void usuarioEnviaUnEmailYaRegistrado() throws Exception {
        DonanteRequestDto dto = new DonanteRequestDto();
        dto.setEmail("donando@gmail.com");

        // Usamos any() porque el JSON deserializado es un objeto nuevo en memoria
        when(registroService.registrarDonante(any(DonanteRequestDto.class)))
                .thenThrow(new EmailRegistradoException("Usuario ya registrado con este email"));

        mockMvc.perform(post("/registro/donantes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(handler().methodName("registrarDonante"))
                .andExpect(status().isConflict()) // Cambia por el HttpStatus que devuelva tu controller (ej. isBadRequest() o isConflict())
                .andExpect(content().string("Usuario ya registrado con este email")); // Opcional, si devuelves el mensaje

        // El verify() es opcional como buena práctica para confirmar que el controller llamó al service:
        verify(registroService).registrarDonante(any(DonanteRequestDto.class));
    }

}
