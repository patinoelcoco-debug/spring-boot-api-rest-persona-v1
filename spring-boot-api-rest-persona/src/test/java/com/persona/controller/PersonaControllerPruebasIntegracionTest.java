package com.persona.controller;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@SpringBootTest
@AutoConfigureMockMvc
public class PersonaControllerPruebasIntegracionTest {

    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        // Aquí podrías inicializar datos o mocks si fuera necesario
    }
   /*
    
    @Test
    public void testListarPersonas() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/personas/listar"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$").isArray())
                .andExpect(MockMvcResultMatchers.jsonPath("$").isNotEmpty());
    }
    */
    /*
    @Test
    public void testAgregarPersona() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/personas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"EMILIANO\",\"telefono\":\"12345689\"}"))
                .andExpect(status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("EMILIANO"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("12345689"));
    }
    */

    /*
    @Test
    public void testGetPersonaById() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/personas/59"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(59));
    }
*/
    /*
    @Test
    public void testModificarPersona() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.put("/personas/1302")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"EMILIANO 1302\",\"telefono\":\"1234-5689\"}"))
                .andExpect(status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("EMILIANO 1302"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("1234-5689"));
    }
*/
    @Test
    public void testEliminarPersona() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete("/personas/1052"))
                .andExpect(status().isOk());
    }
}
