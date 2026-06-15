// controller/CampeaoController.java
package com.estudosJava.Heitor.controller;

import com.estudosJava.Heitor.model.Campeao;
import com.estudosJava.Heitor.model.CampeaoDTO;
import com.estudosJava.Heitor.repository.CampeaoRepository;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/campeoes")
public class CampeaoController {

    private final CampeaoRepository repository;

    public CampeaoController(CampeaoRepository repository) {
        this.repository = repository;
    }

    // Lista apenas nome e elo (via DTO)
    @GetMapping
    public List<CampeaoDTO> listar() {
        return repository.findAll()
                .stream()
                .map(c -> new CampeaoDTO(c.getNome(), c.getElo()))
                .toList();
    }

    // Qualquer usuário autenticado pode criar
    @PostMapping
    public Campeao criar(@Valid @RequestBody Campeao campeao) {
        return repository.save(campeao);
    }

    // Só MESTRE pode deletar
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MESTRE')")
    public void deletar(@PathVariable UUID id) {
        repository.deleteById(id);
    }
}