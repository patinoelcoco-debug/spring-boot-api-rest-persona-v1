package com.persona.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


import org.springframework.http.MediaType;
import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

@WebMvcTest(PersonaController.class)
public class PersonaControllerPruebaUnitariaTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;
    
    @Autowired
    private IPersonaService service;

    @TestConfiguration
    static class TestConfig {
        @Bean
        IPersonaService personaService() {
            return Mockito.mock(IPersonaService.class);
        }
    }

    @Test
    void testListPersonas() throws Exception {
        Persona p1 = new Persona();
        p1.setId(1);
        p1.setNombre("ALEXIS");
        p1.setTelefono("2414144065");

        Persona p2 = new Persona();
        p2.setId(53);
        p2.setNombre("EMILIANO");
        p2.setTelefono("1234566789");

        Mockito.when(service.listPersonas())
               .thenReturn(Arrays.asList(p1, p2));

        mockMvc.perform(get("/personas/listar"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$[0].nombre").value("ALEXIS"))
               .andExpect(jsonPath("$[0].telefono").value("2414144065"))
               .andExpect(jsonPath("$[1].nombre").value("EMILIANO"))
               .andExpect(jsonPath("$[1].telefono").value("1234566789"));
    }
    
    @Test
    void testAgregarPersona() throws Exception {
        Persona p1 = new Persona();
        p1.setId(53);
        p1.setNombre("EMILIANO");
        p1.setTelefono("1234566789");
        

        Mockito.when(service.savePersona(any(Persona.class))).thenReturn(p1);

        mockMvc.perform(post("/personas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(p1)))
               .andExpect(status().isCreated()) 
               .andExpect(jsonPath("$.nombre").value("EMILIANO"))
               .andExpect(jsonPath("$.telefono").value("1234566789"));
    }
    
    @Test
    void testGetPersonaById() throws Exception{
    	Persona p1 = new Persona();
         p1.setId(53);
         p1.setNombre("EMILIANO");
         p1.setTelefono("1234566789");
         
         Mockito.when(service.getPersonasById(53))
         .thenReturn(Optional.of(p1));
         
         
         mockMvc.perform(get("/personas/53"))
         .andExpect(status().isOk())
         .andExpect(jsonPath("$.nombre").value("EMILIANO"))
         .andExpect(jsonPath("$.telefono").value("1234566789"));
        
         
    }
    @Test 
    void testGetPersonaByIdFound() throws Exception{
    	Mockito.when(service.getPersonasById(2)).thenReturn(Optional.empty());
    	mockMvc.perform(get("/personas/22"))
    	.andExpect(status().isNotFound());
    }
    
    
    @Test
    void testModificarPersona() throws Exception {
        Persona p1 = new Persona();
        p1.setId(53);
        p1.setNombre("EMILIANO 53");
        p1.setTelefono("12345689");

        Mockito.when(service.savePersona(any(Persona.class))).thenReturn(p1);

        mockMvc.perform(put("/personas/53")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(p1)))
               .andExpect(status().isCreated()) 
               .andExpect(jsonPath("$.nombre").value("EMILIANO 53"))
               .andExpect(jsonPath("$.telefono").value("12345689"));
    }
    
    @Test
    void testEliminarPersona() throws Exception{
    	Persona p1 = new Persona();
        p1.setId(53);
        p1.setNombre("EMILIANO 53");
        p1.setTelefono("12345689");
        Mockito.when(service.getPersonasById(53)).thenReturn(Optional.of(p1));
        
        mockMvc.perform(delete("/personas/53"))
        .andExpect(status().isOk());
    	
    	
    }
    
    @Test
    void testEliminarPersonaNotFound() throws Exception{
    	Mockito.when(service.getPersonasById(53)).thenReturn(Optional.empty());
    	
    	mockMvc.perform(delete("/persona/53"))
    	.andExpect(status().isNotFound());
    }
    
 
    }
    

