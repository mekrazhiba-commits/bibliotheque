package com.example.bibliotheque.mappers;

import com.example.bibliotheque.dto.LivreDTO;
import com.example.bibliotheque.entities.Livre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LivreMapper {

    @Mapping(source = "auteur.id",     target = "auteurId")
    @Mapping(source = "categorie.id",  target = "categorieId")
    @Mapping(source = "editeur.id",    target = "editeurId")
    @Mapping(source = "auteur.nom",    target = "auteurNom")
    @Mapping(source = "categorie.nom", target = "categorieNom")
    @Mapping(source = "editeur.nom",   target = "editeurNom")
    LivreDTO toDTO(Livre livre);

    @Mapping(target = "auteur",    ignore = true)
    @Mapping(target = "categorie", ignore = true)
    @Mapping(target = "editeur",   ignore = true)
    Livre toEntity(LivreDTO livreDTO);
}