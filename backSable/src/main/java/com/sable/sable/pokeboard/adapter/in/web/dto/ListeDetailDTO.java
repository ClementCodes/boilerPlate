package com.sable.sable.pokeboard.adapter.in.web.dto;

import java.util.List;

import com.sable.sable.pokeboard.adapter.in.web.dto.CarteDTO;

public record ListeDetailDTO(
        Long id,
        String nom,
        List<CarteDTO> cartes) {
}