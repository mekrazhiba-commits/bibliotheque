package com.example.bibliotheque.services;

import com.example.bibliotheque.dto.CategorieDTO;
import com.example.bibliotheque.entities.Categorie;
import com.example.bibliotheque.mappers.CategorieMapper;
import com.example.bibliotheque.repositories.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategorieService {

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private CategorieMapper categorieMapper;

    public CategorieDTO save(CategorieDTO dto) {
        Categorie categorie = categorieMapper.toEntity(dto);
        return categorieMapper.toDTO(categorieRepository.save(categorie));
    }

    public List<CategorieDTO> findAll() {
        return categorieRepository.findAll()
                .stream()
                .map(categorieMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CategorieDTO findById(Long id) {
        Categorie categorie = categorieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categorie non trouvée: " + id));
        return categorieMapper.toDTO(categorie);
    }

    public CategorieDTO update(Long id, CategorieDTO dto) {
        Categorie existing = categorieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categorie non trouvée: " + id));
        existing.setNom(dto.getNom());
        return categorieMapper.toDTO(categorieRepository.save(existing));
    }

    public void delete(Long id) {
        categorieRepository.deleteById(id);
    }
}