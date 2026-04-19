package com.example.visites.repository;

import com.example.visites.model.VisitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitaMedicaRepository extends JpaRepository<VisitaMedica, Long> {
}