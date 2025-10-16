package com.sable.sable.pokeboard.adapter.out.persistence.mapper;

import com.sable.sable.pokeboard.adapter.out.persistence.entity.ListeEntity;
import com.sable.sable.pokeboard.domain.model.Tableau;
import com.sable.sable.pokeboard.adapter.out.persistence.entity.TableauEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TableauMapper {

    private final ListeMapper listeMapper;

    public TableauEntity toEntity(Tableau tableau) {
        if (tableau == null) {
            return null;
        }

        // TODO: La gestion du propriétaire (User) devra être affinée.
        // Pour créer ou mettre à jour un tableau, il faudra probablement récupérer
        // l'entité User correspondante au proprietaireId.
        TableauEntity entity = TableauEntity.builder()
                .id(tableau.getId())
                .nom(tableau.getNom())
                .build();

        entity.setListes(tableau.getListes().stream()
                .map(liste -> {
                    ListeEntity listeEntity = listeMapper.toEntity(liste);
                    listeEntity.setTableau(entity);
                    return listeEntity;
                })
                .collect(Collectors.toList()));

        return entity;
    }

    public Tableau toDomain(TableauEntity entity) {
        if (entity == null) {
            return null;
        }
        return Tableau.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .proprietaireId(entity.getProprietaire() != null ? entity.getProprietaire().getId() : null)
                .listes(entity.getListes().stream()
                        .map(listeMapper::toDomain)
                        .collect(Collectors.toList()))
                .build();
    }
}
