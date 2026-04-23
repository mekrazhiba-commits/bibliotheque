package com.example.bibliotheque.services;

import com.example.bibliotheque.dto.AuteurDTO;
import com.example.bibliotheque.entities.Auteur;
import com.example.bibliotheque.mappers.AuteurMapper;
import com.example.bibliotheque.repositories.AuteurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuteurService {

    @Autowired
    private AuteurRepository auteurRepository;

    @Autowired
    private AuteurMapper auteurMapper;

    public AuteurDTO save(AuteurDTO dto) {
        Auteur auteur = auteurMapper.toEntity(dto);
        return auteurMapper.toDTO(auteurRepository.save(auteur));
    }

    public List<AuteurDTO> findAll() {
        return auteurRepository.findAll()
                .stream()
                .map(auteurMapper::toDTO)
                .collect(Collectors.toList());
    }

    public AuteurDTO findById(Long id) {
        Auteur auteur = auteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auteur non trouvé: " + id));
        return auteurMapper.toDTO(auteur);
    }

    public AuteurDTO update(Long id, AuteurDTO dto) {
        Auteur existing = auteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auteur non trouvé: " + id));
        existing.setNom(dto.getNom());
        existing.setPrenom(dto.getPrenom());
        return auteurMapper.toDTO(auteurRepository.save(existing));
    }

    public void delete(Long id) {
        auteurRepository.deleteById(id);
    }
}