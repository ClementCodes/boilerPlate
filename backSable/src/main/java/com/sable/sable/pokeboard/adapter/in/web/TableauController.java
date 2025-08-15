package com.sable.sable.pokeboard.adapter.in.web;

import com.sable.sable.pokeboard.domain.port.in.TableauUseCase;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sable.sable.pokeboard.adapter.in.web.dto.TableauDetailDTO;

@RestController
@RequestMapping("/api/v1/pokeboard/tableaux")
@RequiredArgsConstructor
public class TableauController {

    private final TableauUseCase tableauUseCase; // Injection du port, pas de l'implémentation

    @GetMapping("/{id}")
    public ResponseEntity<TableauDetailDTO> getTableauById(@PathVariable Long id) {
        // 1. On appelle la méthode du cas d'usage pour récupérer les données
        TableauDetailDTO tableauDto = tableauUseCase.getTableauDetailById(id);

        // 2. On retourne les données dans une réponse HTTP avec le statut "200 OK"
        return ResponseEntity.ok(tableauDto);
    }
}
