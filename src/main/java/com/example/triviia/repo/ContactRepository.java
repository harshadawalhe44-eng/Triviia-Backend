package com.example.triviia.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.triviia.entity.Contact;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

	
}
