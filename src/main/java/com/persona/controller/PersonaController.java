package com.persona.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

@CrossOrigin(origins = "http://localhost:4200", maxAge = 3600)
@RestController
@RequestMapping({"personas"})
public class PersonaController {

	@Autowired
	private IPersonaService service;

	//ENDPOINT, GET: http://localhost:7575/personas/listar
	@GetMapping("listar")
	public List<Persona> listAllPersonas(){
		List<Persona> personas = (List<Persona>) service.listPersonas();
		return personas;
	}
	
	//ENDPOINT, GET: http://localhost:7575/personas/4
	@GetMapping("/{id}")
	public ResponseEntity<Persona> getPersonaById(@PathVariable int id){
		Optional<Persona> persona = service.getPersonaById(id);
		if (persona.isPresent()) {
			//RETORNA AL OBJECT PERSONA CON ESTADO HTTP 200 OK
			return ResponseEntity.ok(persona.get());
		}else{
			//RETORNA ESTADO HTTP 404 NOT FOUND SI NO SE ENCUENTRA
			return ResponseEntity.notFound().build();
		}
	}
	
	/*
	 * @RequestBody RECUPERA LOS DATOS JSON QUE SE ENVÍAN A LA API.
	 */
	@PostMapping
	public ResponseEntity<Persona> agregarPersona(@RequestBody Persona persona){
		persona = service.savePersona(persona);
		//ENVÍA STATUS 201 OK
		return new ResponseEntity<>(persona,HttpStatus.CREATED); 
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Persona> modificarPersona(
	@RequestBody Persona persona, @PathVariable int id){
		persona.setId(id);
		persona = service.savePersona(persona);
		return new ResponseEntity<>(persona,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarPersona(@PathVariable int id){
		Optional<Persona> persona = service.getPersonaById(id);
		if(persona.isPresent()) {
			service.deletePersona(id);
			//RETORNA STATUS 200 OK
			return ResponseEntity.ok().build();
		}else {
			//RETORNA STATUS 404 NOT FOUND SINO SE ENCUENTRA LA PERSONA
			return ResponseEntity.notFound().build();
		}
	}
	 
}