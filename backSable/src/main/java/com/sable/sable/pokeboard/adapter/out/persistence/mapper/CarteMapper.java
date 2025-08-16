package com.sable.sable.pokeboard.adapter.out.persistence.mapper;

import com.sable.sable.pokeboard.domain.model.Carte;
import com.sable.sable.pokeboard.adapter.out.persistence.entity.CarteEntity;
import org.springframework.stereotype.Component;

@Component
public class CarteMapper {

    public CarteEntity toEntity(Carte carte) {
        if (carte == null) {
            return null;
        }
        return CarteEntity.builder()
                .id(carte.getId())
                .titre(carte.getTitre())
                .description(carte.getDescription())
                // La référence à l'entité ListeEntity parente sera gérée par le ListeMapper
                .build();
    }

    public Carte toDomain(CarteEntity entity) {
        if (entity == null) {
            return null;
        }
        return Carte.builder()
                .id(entity.getId())
                .titre(entity.getTitre())
                .description(entity.getDescription())
                .build();
    }
}
