package com.example.bibliotheque.services;

import com.example.bibliotheque.dto.EditeurDTO;
import com.example.bibliotheque.entities.Editeur;
import com.example.bibliotheque.mappers.EditeurMapper;
import com.example.bibliotheque.repositories.EditeurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EditeurService {

    @Autowired
    private EditeurRepository editeurRepository;

    @Autowired
    private EditeurMapper editeurMapper;

    public EditeurDTO save(EditeurDTO dto) {
        Editeur editeur = editeurMapper.toEntity(dto);
        return editeurMapper.toDTO(editeurRepository.save(editeur));
    }

    public List<EditeurDTO> findAll() {
        return editeurRepository.findAll()
                .stream()
                .map(editeurMapper::toDTO)
                .collect(Collectors.toList());
    }

    public EditeurDTO findById(Long id) {
        Editeur editeur = editeurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Editeur non trouvé: " + id));
        return editeurMapper.toDTO(editeur);
    }

    public EditeurDTO update(Long id, EditeurDTO dto) {
        Editeur existing = editeurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Editeur non trouvé: " + id));
        existing.setNom(dto.getNom());
        existing.setAdresse(dto.getAdresse());
        return editeurMapper.toDTO(editeurRepository.save(existing));
    }

    public void delete(Long id) {
        editeurRepository.deleteById(id);
    }
}