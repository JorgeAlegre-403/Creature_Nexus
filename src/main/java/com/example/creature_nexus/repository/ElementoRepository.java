package com.example.creature_nexus.repository;

import com.example.creature_nexus.model.Elemento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ElementoRepository extends JpaRepository<Elemento,Long> {
    Optional<Elemento> findByNombre(String nombre);
}
