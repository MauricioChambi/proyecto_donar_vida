package ar.edu.donaciones.controllers;

import ar.edu.donaciones.service.RegistroService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

public class RegistroControllerTest {

    private RegistroController registroController;
    private RegistroService registroService;

    @BeforeEach
    public void init() {
        registroController = new RegistroController(this.registroService);
        registroService = mock(RegistroService.class);
    }

    @Test
    public void dadoQueUnUsuarioSeRegistraComoDonanteSeVaGuardarEnLaBaseDeDatos() {

    }
}
