package com.persona.controller;

import static org.mockito.ArgumentMatchers.any;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

@WebMvcTest(PersonaController.class)
public class PersonaControllerPruebasUnitariasTest {

	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
	private IPersonaService service;
	
	@Autowired
	private ObjectMapper objectMapper;

	/*
	 * CONFIGURACIÓN DEL EMTODO test
	 */
	
	@TestConfiguration
	static class TestConfig{
		@Bean
		IPersonaService personaService() {
			return Mockito.mock(IPersonaService.class);
		}
	}
	
	 // TEST DEL RECURSO GET: listar
	
	 @Test
	 void testListAllPersonas() throws Exception{
		 Persona p1 = new Persona();
		 p1.setId(2);
		 p1.setNombre("KARLA");
		 p1.setTelefono("222");
		 
		 Mockito.when(service.listPersonas()).thenReturn(Arrays.asList(p1));
		 
		  // PRUEBA UNITARIA: COMPRUEBA EL CORRECTO FUNCIONAMIENTO Y
		  // QUE EL VALOR DE RETORNO ES EL ESPERADO.
		 
		 mockMvc.perform(get("/personas/listar"))
		 .andExpect(status().isOk())
		 .andExpect(jsonPath("$[0].nombre").value("KARLA"))
		 .andExpect(jsonPath("$[0].telefono").value("222"));
	 }
	
	
	 /*
	  * TEST DEL RECURSO POST
	  */
	 @Test
	 void testAgregarPersona() throws Exception{
		 Persona p1 = new Persona();
		 p1.setId(1);
		 p1.setNombre("JUAN");
		 p1.setTelefono("444");
		 
		 Mockito.when(service.savePersona(any(Persona.class)))
		 .thenReturn(p1);
		 
		 mockMvc.perform(post("/personas")
				 .contentType(MediaType.APPLICATION_JSON)
				 .content(objectMapper.writeValueAsString(p1)))
		 .andExpect(status().isCreated())
		 .andExpect(jsonPath("$.nombre").value("JUAN"))
		 .andExpect(jsonPath("$.telefono").value("444"));
		 
	 }
	 /*
	  * TEST DEL RECURSO POST
	  */
	 @Test
	 void testModificarPersona() throws Exception{

		 Persona p1 = new Persona();
		 p1.setId(1);
		 p1.setNombre("JUAN");
		 p1.setTelefono("444");

		 Mockito.when(service.savePersona(any(Persona.class)))
		 .thenReturn(p1);
		
		 mockMvc.perform(put("/personas/1")
				 .contentType(MediaType.APPLICATION_JSON)
				 .content(objectMapper.writeValueAsString(p1)))
		 .andExpect(status().isCreated())
		 .andExpect(jsonPath("$.nombre").value("JUAN"))
		 .andExpect(jsonPath("$.telefono").value("444"));
		
	 }
	@Test
	 void testGetPersonaById() throws Exception{

		 Persona p1 = new Persona();
		 p1.setId(1);
		 p1.setNombre("JUAN");
		 p1.setTelefono("444");

		 Mockito.when(service.getPersonaById(1)).thenReturn(Optional.of(p1));
		
		 mockMvc.perform(get("/personas/1"))
		 .andExpect(status().isOk())
		 .andExpect(jsonPath("$.nombre").value("JUAN"))
		 .andExpect(jsonPath("$.telefono").value("444"));	
	 }
	 
	
	 @Test
	 void testGetPersonaByIdNotFound() throws Exception {
		 Mockito.when(service.getPersonaById(1000))
		 .thenReturn(Optional.empty());
		 
		 mockMvc.perform(get("/personas/1000"))
		 .andExpect(status().isNotFound());
	 }

	 @Test
	 void testEliminarPersona() throws Exception{
		 Persona p1 = new Persona();
		 p1.setId(1);
		 p1.setNombre("JUAN");
		 p1.setTelefono("444");

		 Mockito.when(service.getPersonaById(1)).thenReturn(Optional.of(p1));
		 Mockito.doNothing().when(service).deletePersona(1);
		 
		 mockMvc.perform(delete("/personas/1"))
		 .andExpect(status().isOk());
	 }
 
	 @Test
	 void testEliminarPersonaNotFound() throws Exception {
		 Mockito.when(service.getPersonaById(1000))
		 .thenReturn(Optional.empty());
		 
		 mockMvc.perform(delete("/personas/1000"))
		 .andExpect(status().isNotFound());
	 }
	 
}













