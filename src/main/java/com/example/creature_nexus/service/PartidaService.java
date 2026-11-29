package com.example.creature_nexus.service;

import com.example.creature_nexus.model.Partida;
import com.example.creature_nexus.repository.PartidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PartidaService {

    @Autowired
    private PartidaRepository partidaRepository;

    public Partida guardarPartidaFinalizada(Partida partida) {
        return partidaRepository.save(partida);
    }

    public List<Partida> obtenerHistorial(Integer filtroRondas) {
        List<Partida> todas = partidaRepository.findAllByOrderByFechaHoraDesc();
        if (filtroRondas == null || filtroRondas == 0) {
            return todas;
        }
        return todas.stream()
                .filter(p -> p.getTipoPartida() == filtroRondas)
                .collect(Collectors.toList());
    }
}
