package com.example.demo.repositories;

import com.example.demo.entities.Activity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
	public List <Activity> findByChapitreId(Long id);
}