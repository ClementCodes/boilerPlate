package com.sable.sable.pokeboard.adapter.in.web.dto;

import java.util.List;

public record TableauDetailDTO(
        Long id,
        String nom,
        List<ListeDetailDTO> listes) {
}