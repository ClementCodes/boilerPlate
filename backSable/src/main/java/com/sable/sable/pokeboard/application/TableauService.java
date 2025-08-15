package com.sable.sable.pokeboard.application;

import com.sable.sable.pokeboard.adapter.in.web.dto.CarteDTO;
import com.sable.sable.pokeboard.adapter.in.web.dto.ListeDetailDTO;
import com.sable.sable.pokeboard.adapter.in.web.dto.TableauDetailDTO;
import com.sable.sable.pokeboard.domain.model.Tableau;
import com.sable.sable.pokeboard.domain.port.in.TableauUseCase;
import com.sable.sable.pokeboard.domain.port.out.TableauRepositoryPort;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TableauService implements TableauUseCase {

    private final TableauRepositoryPort tableauRepositoryPort; // Dépendance vers le port, pas l'implémentation

    @Override
    @Transactional(readOnly = true)
    public TableauDetailDTO getTableauDetailById(Long id) {
        // 1. On récupère le modèle de domaine via le port de persistance
        Tableau tableau = tableauRepositoryPort.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tableau non trouvé avec l'id : " + id));

        // 2. On transforme le modèle de domaine et ses listes/cartes en DTOs
        return new TableauDetailDTO(
                tableau.getId(),
                tableau.getNom(),
                tableau.getListes().stream()
                        .map(liste -> new ListeDetailDTO(
                                liste.getId(),
                                liste.getNom(),
                                liste.getCartes().stream()
                                        .map(carte -> new CarteDTO(
                                                carte.getId(),
                                                carte.getTitre(),
                                                carte.getDescription()))
                                        .collect(Collectors.toList())
                        ))
                        .collect(Collectors.toList())
        );
    }
}
