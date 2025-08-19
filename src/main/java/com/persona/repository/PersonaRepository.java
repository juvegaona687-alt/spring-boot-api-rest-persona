package com.persona.repository;

import org.springframework.data.repository.CrudRepository;

import com.persona.modelo.Persona;

/*
 * Integer: Object java, convierte los datos bytes = URI.
 */

public interface PersonaRepository extends CrudRepository<Persona, Integer>{

}
