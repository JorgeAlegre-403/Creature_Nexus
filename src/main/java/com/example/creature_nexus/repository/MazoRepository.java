package com.example.creature_nexus.repository;

import com.example.creature_nexus.model.Mazo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MazoRepository extends JpaRepository<Mazo, Long> {

    Optional<Mazo> findByCodigo(String codigo);

    List<Mazo> findByEsPredeterminadoTrue();

    List<Mazo> findByEsPredeterminadoFalse();

    boolean existsByNombre(String nombre);

    boolean existsByNombreAndIdNot(String nombre, Long id);

    List<Mazo> id(Long id);
}
