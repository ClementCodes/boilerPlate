package com.sable.sable.service.pokeboard.impl;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sable.sable.dto.pokeboard.CarteDTO;
import com.sable.sable.dto.pokeboard.ListeDetailDTO;
import com.sable.sable.dto.pokeboard.TableauDetailDTO;
import com.sable.sable.model.pokeboard.Tableau;
import com.sable.sable.repository.pokeboard.TableauRepository;
import com.sable.sable.service.pokeboard.TableauService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service // Indique à Spring que cette classe est un service (un bean)
@RequiredArgsConstructor // Annotation de Lombok qui crée un constructeur pour les champs 'final' (pour
                         // l'injection)
public class TableauServiceImpl implements TableauService {

    // On déclare le repository comme 'final' pour s'assurer qu'il est bien injecté
    private final TableauRepository tableauRepository;

    @Override
    @Transactional(readOnly = true) // 'readOnly=true' est une optimisation pour les opérations de lecture
    public TableauDetailDTO getTableauDetailById(Long id) {
        // 1. On récupère l'entité Tableau depuis la base de données
        Tableau tableau = tableauRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tableau non trouvé avec l'id : " + id));

        // 2. On transforme l'entité et ses listes/cartes en DTOs avec des Streams Java
        return new TableauDetailDTO(
                tableau.getId(),
                tableau.getNom(),
                tableau.getListes().stream()
                        .map(liste -> new ListeDetailDTO( // Pour chaque liste de l'entité...
                                liste.getId(),
                                liste.getNom(),
                                liste.getCartes().stream()
                                        .map(carte -> new CarteDTO( // Pour chaque carte de la liste...
                                                carte.getId(),
                                                carte.getTitre(),
                                                carte.getDescription()))
                                        .collect(Collectors.toList()) // ...on les collecte dans une List<CarteDTO>
                        ))
                        .collect(Collectors.toList()) // ...on les collecte dans une List<ListeDetailDTO>
        );
    }
}