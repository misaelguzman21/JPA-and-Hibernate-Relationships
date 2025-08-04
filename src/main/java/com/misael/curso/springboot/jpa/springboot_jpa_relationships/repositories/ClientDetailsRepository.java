package com.misael.curso.springboot.jpa.springboot_jpa_relationships.repositories;

import org.springframework.data.repository.CrudRepository;

import com.misael.curso.springboot.jpa.springboot_jpa_relationships.entities.ClientDetails;


public interface ClientDetailsRepository extends CrudRepository<ClientDetails, Long> {

}
