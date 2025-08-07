package com.sable.sable.dto.pokeboard;

import java.util.List;

public record TableauDetailDTO(
        Long id,
        String nom,
        List<ListeDetailDTO> listes) {
}