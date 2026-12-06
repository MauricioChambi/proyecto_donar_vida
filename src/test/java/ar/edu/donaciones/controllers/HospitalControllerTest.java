package ar.edu.donaciones.controllers;

import ar.edu.donaciones.dto.UserHospitalDto;
import ar.edu.donaciones.service.HospitalServiceImpl;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.handler;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(HospitalController.class)
/*Le dice a Spring: "No enciendas toda la aplicación ni te conectes a la base de datos real.
Enciende únicamente la puerta de entrada web (HospitalController)".
Esto hace que el test arranque en un par de segundos.*/
public class HospitalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    /*
    * esta anotacion, hace que cuando el @webmvctest levanta todos los bean de spring. A este lo simula
    * en cambio los otros bean son reales.
    * */
    private HospitalServiceImpl hospitalService;

    @Test
    public void ingresarPorLaUrlAlPanelDelHospital() throws Exception {
        when(hospitalService.obtenerUsuarioId(1L))
                .thenReturn(new UserHospitalDto("Mauricio", "hospital"));

        //verifica el acceso exitoso de la ruta
        mockMvc.perform(get("/hospital/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(handler().methodName("buscarUsuarioById"))
                .andExpect((jsonPath("$.nombre").value("Mauricio")));

        verify(hospitalService).obtenerUsuarioId(1L);
    }

    @Test
    public void ingresaUnUsuarioNoExistenteAlPanelHospital() throws Exception {
        when(hospitalService.obtenerUsuarioId(2L)).thenReturn(null);

        mockMvc.perform(get("/hospital/{id}", 2L))
                .andExpect(status().isNotFound())
                .andExpect(handler().methodName("buscarUsuarioById"));

        verify(hospitalService).obtenerUsuarioId(2L);
    }
}
