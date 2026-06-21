package com.mendozaterrones.repository;

import com.mendozaterrones.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository ya trae CRUD completo
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
}