package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.HospitalResponseDto;
import ar.edu.donaciones.service.HospitalServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HospitalController.class)
@WithMockUser(roles = "HOSPITAL")
public class HospitalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HospitalServiceImpl hospitalService;

    @Test
    public void ingresarPorLaUrlAlPanelDelHospital() throws Exception {
        when(hospitalService.obtenerUsuarioId(1L))
                .thenReturn(new HospitalResponseDto("Mauricio", "hospital"));

        mockMvc.perform(get("/hospital/hospital/usuario/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(handler().methodName("buscarUsuarioById"))
                .andExpect((jsonPath("$.nombre").value("Mauricio")));

        verify(hospitalService).obtenerUsuarioId(1L);
    }

    @Test
    public void ingresaUnUsuarioNoExistenteAlPanelHospital() throws Exception {
        when(hospitalService.obtenerUsuarioId(2L)).thenReturn(null);

        mockMvc.perform(get("/hospital/hospital/usuario/{id}", 2L))
                .andExpect(status().isNotFound())
                .andExpect(handler().methodName("buscarUsuarioById"));

        verify(hospitalService).obtenerUsuarioId(2L);
    }
}
