package com.example.bibliotheque.mappers;

import com.example.bibliotheque.dto.EditeurDTO;
import com.example.bibliotheque.entities.Editeur;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EditeurMapper {
    EditeurDTO toDTO(Editeur editeur);

    @Mapping(target = "livres", ignore = true)
    Editeur toEntity(EditeurDTO editeurDTO);
}