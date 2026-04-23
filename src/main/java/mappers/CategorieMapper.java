package com.example.bibliotheque.mappers;

import com.example.bibliotheque.dto.CategorieDTO;
import com.example.bibliotheque.entities.Categorie;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategorieMapper {
    CategorieDTO toDTO(Categorie categorie);

    @Mapping(target = "livres", ignore = true)
    Categorie toEntity(CategorieDTO categorieDTO);
}