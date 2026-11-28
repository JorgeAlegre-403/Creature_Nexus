package com.example.create_nexus.repository;

import com.example.create_nexus.model.Partida;
import jakarta.servlet.http.Part;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartidaRepository extends JpaRepository<Part,Long> {
    List<Partida> findAllByOrderByFechaHoraDesc();
}
