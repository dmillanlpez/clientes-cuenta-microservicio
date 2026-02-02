package com.diegomillan.clientescuentas;

import com.diegomillan.clientescuentas.infrastructure.web.dto.ActualizarSaldoDTO;
import com.diegomillan.clientescuentas.infrastructure.web.dto.CuentaRequestDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDate;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
class CientesCuentasApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void listarClientes() throws Exception {
        mockMvc.perform(get("/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(Matchers.greaterThanOrEqualTo(5)));
    }


    @Test
    void listarMayoresDeEdad() throws Exception {
        mockMvc.perform(get("/clientes/mayores-de-edad"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].fechaNacimiento").value(
                        Matchers.everyItem(Matchers.lessThanOrEqualTo(LocalDate.now().minusYears(18).toString()))
                ));
    }

    @Test
    void clientesConCuentasSuperioresA() throws Exception {

        var cuenta = new CuentaRequestDTO("12345678A", "NORMAL", 15000.0);

        mockMvc.perform(post("/cuentas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cuenta)))
                .andExpect(status().isCreated());

        // Ahora sí debería aparecer
        mockMvc.perform(get("/clientes/con-cuenta-superior-a/10000"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].dni").value(Matchers.hasItem("12345678A")));
    }


    @Test
    void crearCuenta() throws Exception {
        var cuentaExistente = new CuentaRequestDTO("12345678A", "NORMAL", 5000.0);
        var cuentaNuevo = new CuentaRequestDTO("99999999Z", "NORMAL", 3000.0);

        mockMvc.perform(post("/cuentas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cuentaExistente)))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/cuentas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cuentaNuevo)))
                .andExpect(status().isCreated());
    }

    @Test
    void actualizarSaldo() throws Exception {
        var actualizar = new ActualizarSaldoDTO(18000.0);

        mockMvc.perform(put("/cuentas/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(actualizar)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(18000.0));
    }

    @Test
    void obtenerClientePorDni() throws Exception {
        mockMvc.perform(get("/clientes/12345678A"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Diego"));
    }
}
