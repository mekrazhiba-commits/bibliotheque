package com.example.bibliotheque.mappers;

import com.example.bibliotheque.dto.AuteurDTO;
import com.example.bibliotheque.entities.Auteur;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuteurMapper {
    AuteurDTO toDTO(Auteur auteur);

    @Mapping(target = "livres", ignore = true)
    Auteur toEntity(AuteurDTO auteurDTO);
}
