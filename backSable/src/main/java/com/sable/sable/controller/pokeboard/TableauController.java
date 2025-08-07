package com.sable.sable.controller.pokeboard;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sable.sable.dto.pokeboard.TableauDetailDTO;
import com.sable.sable.service.pokeboard.TableauService;

import lombok.RequiredArgsConstructor;

@RestController // Indique à Spring que cette classe est un contrôleur REST
@RequestMapping("/api/v1/pokeboard/tableaux") // Définit le préfixe de l'URL pour toutes les méthodes de ce contrôleur
@RequiredArgsConstructor // Pour l'injection de dépendances du service
public class TableauController {

    private final TableauService tableauService;

    // Cette méthode répondra aux requêtes GET sur /api/v1/pokeboard/tableaux/{id}
    @GetMapping("/{id}")
    public ResponseEntity<TableauDetailDTO> getTableauById(@PathVariable Long id) {
        // 1. On appelle la méthode du service pour récupérer les données
        TableauDetailDTO tableauDto = tableauService.getTableauDetailById(id);

        // 2. On retourne les données dans une réponse HTTP avec le statut "200 OK"
        return ResponseEntity.ok(tableauDto);
    }
}