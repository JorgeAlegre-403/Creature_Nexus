package com.example.creature_nexus.service;

import com.example.creature_nexus.model.Mazo;
import com.example.creature_nexus.repository.MazoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class MazoService {
    private MazoRepository mazoRepository;

    public List<Mazo> listarTodas() {
        return mazoRepository.findAll();
    }

    public List<Mazo> listarMazoJugador() {
        return mazoRepository.findByEsPredeterminadoFalse();
    }

    public Mazo obternerPorId(Long id) {
        return mazoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No se ha encontrado ese mazo por ese ID."));
    }

    public Mazo obtenerMazoRivalAleatorio() {
        List<Mazo> mazoCPU = mazoRepository.findByEsPredeterminadoTrue();
        if (mazoCPU.isEmpty()) {
            throw new IllegalStateException("No hay mazos predefinidos para la CPU.");
        }
        Random r = new Random();
        return mazoCPU.get(r.nextInt(mazoCPU.size()));
    }

    public Mazo guardar(Mazo mazo) {
        if (mazo.getId() != null) {
            Mazo existente = obternerPorId(mazo.getId());
            if (existente.isEsPredeterminado()) {
                throw new IllegalStateException("Los mazos predfdefinidos del ordenador no puede modificarse");
            }
        }
        if (!mazo.esValido()) {
            throw new IllegalArgumentException("El mazo no cumple las reglas: debe tener exactamente 8 cartas, coste <= 100 y al menos 2 de cada elemento.");
        }
        return mazoRepository.save(mazo);
    }

    public void eliminar(Long id) {
        Mazo mazo = obternerPorId(id);
        if (mazo.isEsPredeterminado()) {
            throw new IllegalStateException("Los mazos predeterminados no se pueden borrar.");
        }
        mazoRepository.deleteById(id);
    }
}
