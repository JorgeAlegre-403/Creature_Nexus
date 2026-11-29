package com.example.creature_nexus.repository;

import com.example.creature_nexus.model.Partida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartidaRepository extends JpaRepository<Partida,Long> {
    List<Partida> findAllByOrderByFechaHoraDesc();
}
