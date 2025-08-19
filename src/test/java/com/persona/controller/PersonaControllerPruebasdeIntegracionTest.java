package com.persona.controller;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.persona.modelo.Persona;

@SpringBootTest
@AutoConfigureMockMvc
public class PersonaControllerPruebasdeIntegracionTest {

	@Autowired
	private MockMvc mockMvc;
	
	@BeforeEach
	public void setup() {
		/*
		 * AGREGAR CONFIGURACIÓN INICIAL ANTES DE CADA PRUEBA(OPCIONAL)
		 * POR EJEMPLO: LIMPIAR LA BD, CREAR DATOS DE PRUEBA, ETC..
		 */
	}

	@Test
	public void testListarPersonas() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/listar"))
		//ESPERA EL CÓDIGO 200 OK
		.andExpect(status().isOk()) 
		//ASEGURA QUE LA RESPUESTA SEA UN ARREGLO
		.andExpect(MockMvcResultMatchers.jsonPath("$").isArray())
		//ASEGURA QUE LA RESPUESTA NO ESTE VACÍA
		.andExpect(MockMvcResultMatchers.jsonPath("$").isNotEmpty());
	}
	
	@Test
	public void testAgregarPersona() throws Exception{
		Persona persona = new Persona();
		persona.setNombre("JUAN");
		persona.setTelefono("111");
		
		mockMvc.perform(MockMvcRequestBuilders
				.post("/personas")
				.contentType("application/json")
				.content("{\"nombre\":\"JUAN\",\"telefono\":\"111\"}"))
		//ESPERA UN CODIGO 201 CREATED
		.andExpect(status().isCreated())
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("JUAN"))
		.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("111"));
	}
	
	@Test
	public void testGetPersonaById() throws Exception{
		//SIMULA QUE EXISTE LA PERSONA CON ID 1 EN LA BD
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/1"))
		//ESPERA CÓDIGO 200 OK
		.andExpect(status().isOk())
		.andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1));
	}
	
	@Test
	public void testModificarPersona() throws Exception{
		//SIMULA QUE EXISTE LA PERSONA CON ID 1 EN LA BD 
		mockMvc.perform(MockMvcRequestBuilders
				.put("/personas/1")
				.contentType("application/json")
				.content("{\"nombre\":\"JUAN\",\"telefono\":\"111\"}"))
		//ESPERA UN CODIGO 201 CREATED
		.andExpect(status().isCreated())
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("JUAN"))
		.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("111"));
	}
	
	@Test
	public void testEliminarPersona() throws Exception{
		//SIMULA QUE EXISTE LA PERSONA CON ID 1 EN LA BD 
		mockMvc.perform(MockMvcRequestBuilders.delete("/personas/1"))
		//ESPERA UN CODIGO 200 CREATED
		.andExpect(status().isOk());
	}
	
}

















