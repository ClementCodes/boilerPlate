package com.sable.sable.pokeboard.adapter.out.persistence.mapper;

import com.sable.sable.pokeboard.domain.model.Liste;
import com.sable.sable.pokeboard.adapter.out.persistence.entity.CarteEntity;
import com.sable.sable.pokeboard.adapter.out.persistence.entity.ListeEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ListeMapper {

    private final CarteMapper carteMapper;

    public ListeEntity toEntity(Liste liste) {
        if (liste == null) {
            return null;
        }

        ListeEntity entity = ListeEntity.builder()
                .id(liste.getId())
                .nom(liste.getNom())
                .build();

        // On mappe les cartes et on établit la relation bidirectionnelle
        entity.setCartes(liste.getCartes().stream()
                .map(carte -> {
                    CarteEntity carteEntity = carteMapper.toEntity(carte);
                    carteEntity.setListe(entity); // Important: on définit la référence retour
                    return carteEntity;
                })
                .collect(Collectors.toList()));

        return entity;
    }

    public Liste toDomain(ListeEntity entity) {
        if (entity == null) {
            return null;
        }
        return Liste.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .cartes(entity.getCartes().stream()
                        .map(carteMapper::toDomain)
                        .collect(Collectors.toList()))
                .build();
    }
}
