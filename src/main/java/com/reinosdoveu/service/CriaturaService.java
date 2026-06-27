package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.CriaturaResponse;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.repository.CriaturaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CriaturaService {

    private final CriaturaRepository criaturaRepository;

    public CriaturaService(CriaturaRepository criaturaRepository) {
        this.criaturaRepository = criaturaRepository;
    }

    public List<CriaturaResponse> listar() {
        return criaturaRepository.findAll()
                .stream()
                .map(CriaturaResponse::new)
                .toList();
    }

    public Criatura buscarEntidadePorId(Long id) {
        return criaturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Criatura não encontrada com ID: " + id));
    }
}