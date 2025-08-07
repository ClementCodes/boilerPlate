package com.sable.sable.dto.pokeboard;

import java.util.List;

public record ListeDetailDTO(
        Long id,
        String nom,
        List<CarteDTO> cartes) {
}