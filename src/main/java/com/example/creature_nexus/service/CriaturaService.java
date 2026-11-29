package com.example.creature_nexus.service;

import com.example.creature_nexus.model.Criatura;
import com.example.creature_nexus.repository.CriaturaRepository;
import com.example.creature_nexus.repository.ElementoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOError;
import java.io.IOException;
import java.util.List;

@Service
public class CriaturaService {

    private CriaturaRepository criaturaRepository;

    private ElementoRepository elementoRepository;

    private final String UPLOAD_DIR = "src/main/resources/static/uploads/";

    public List<Criatura> listarTodas() {
        return criaturaRepository.findAll();
    }

    public List<Criatura> listarPorElemento(Long id) {
        if (id==null){
            return criaturaRepository.findAll();
        }
        return criaturaRepository.findByElementoId(id);
    }

    public Criatura obtenerPorId(Long id){
        return criaturaRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("No se ha encontrado la criatura por ese ID."));
    }
    public boolean estaEnAlgunMazo(Criatura criatura){
        return criatura.getMazos() != null && !criatura.getMazos().isEmpty();
    }

    public void eliminar(Long id){
        Criatura criatura = obtenerPorId(id);
        if (estaEnAlgunMazo(criatura)){
            throw new IllegalStateException("No se puede eliminar la criatura");
        }
        criaturaRepository.deleteById(id);
    }

    public Criatura guardar(Criatura criatura, MultipartFile archivoImagen) throws IOException {
        if ()
    }
}
