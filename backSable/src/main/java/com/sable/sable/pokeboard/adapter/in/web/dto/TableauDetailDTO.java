package com.sable.sable.pokeboard.adapter.in.web.dto;

import java.util.List;

import com.sable.sable.pokeboard.adapter.in.web.dto.ListeDetailDTO;

public record TableauDetailDTO(
                Long id,
                String nom,
                List<ListeDetailDTO> listes) {
}