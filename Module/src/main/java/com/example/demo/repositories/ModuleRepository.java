package com.example.demo.repositories;

import com.example.demo.entities.EntityModule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModuleRepository extends JpaRepository<EntityModule, Long> {
	
}