package com.example.bibliotheque.services;

import com.example.bibliotheque.dto.LivreDTO;
import com.example.bibliotheque.entities.*;
import com.example.bibliotheque.mappers.LivreMapper;
import com.example.bibliotheque.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LivreService {

    @Autowired
    private LivreRepository livreRepository;
    @Autowired
    private AuteurRepository auteurRepository;
    @Autowired
    private CategorieRepository categorieRepository;
    @Autowired
    private EditeurRepository editeurRepository;
    @Autowired
    private LivreMapper livreMapper;

    public LivreDTO save(LivreDTO dto) {
        Livre livre = livreMapper.toEntity(dto);

        Auteur auteur = auteurRepository.findById(dto.getAuteurId())
                .orElseThrow(() -> new RuntimeException("Auteur non trouvé: " + dto.getAuteurId()));
        livre.setAuteur(auteur);

        Categorie categorie = categorieRepository.findById(dto.getCategorieId())
                .orElseThrow(() -> new RuntimeException("Categorie non trouvée: " + dto.getCategorieId()));
        livre.setCategorie(categorie);

        Editeur editeur = editeurRepository.findById(dto.getEditeurId())
                .orElseThrow(() -> new RuntimeException("Editeur non trouvé: " + dto.getEditeurId()));
        livre.setEditeur(editeur);

        return livreMapper.toDTO(livreRepository.save(livre));
    }

    public List<LivreDTO> findAll() {
        return livreRepository.findAll()
                .stream()
                .map(livreMapper::toDTO)
                .collect(Collectors.toList());
    }

    public LivreDTO findById(Long id) {
        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livre non trouvé: " + id));
        return livreMapper.toDTO(livre);
    }

    public LivreDTO update(Long id, LivreDTO dto) {
        Livre existing = livreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livre non trouvé: " + id));

        existing.setTitre(dto.getTitre());
        existing.setPages(dto.getPages());
        existing.setDatePublication(dto.getDatePublication());

        if (dto.getAuteurId() != null) {
            Auteur auteur = auteurRepository.findById(dto.getAuteurId())
                    .orElseThrow(() -> new RuntimeException("Auteur non trouvé: " + dto.getAuteurId()));
            existing.setAuteur(auteur);
        }
        if (dto.getCategorieId() != null) {
            Categorie categorie = categorieRepository.findById(dto.getCategorieId())
                    .orElseThrow(() -> new RuntimeException("Categorie non trouvée: " + dto.getCategorieId()));
            existing.setCategorie(categorie);
        }
        if (dto.getEditeurId() != null) {
            Editeur editeur = editeurRepository.findById(dto.getEditeurId())
                    .orElseThrow(() -> new RuntimeException("Editeur non trouvé: " + dto.getEditeurId()));
            existing.setEditeur(editeur);
        }

        return livreMapper.toDTO(livreRepository.save(existing));
    }

    public void delete(Long id) {
        livreRepository.deleteById(id);
    }
}