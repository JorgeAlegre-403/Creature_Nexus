package com.example.creature_nexus.repository;

import com.example.creature_nexus.model.Criatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CriaturaRepository extends JpaRepository<Criatura,Long> {
    Optional<Criatura> findByCodigo(String codigo);
    Optional<Criatura> findByNombre(String nombre);
    boolean existsByNombre(String nombre);
    boolean existsAllByNombreAndIdNot(String nombre, Long id);
    List<Criatura> findByElementoId(Long elementoId);

}
