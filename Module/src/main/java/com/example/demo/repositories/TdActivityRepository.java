package com.example.demo.repositories;

import com.example.demo.entities.TdActivity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TdActivityRepository extends JpaRepository<TdActivity, Long> {
}