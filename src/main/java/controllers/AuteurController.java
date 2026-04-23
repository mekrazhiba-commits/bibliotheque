package com.example.bibliotheque.controllers;

import com.example.bibliotheque.dto.AuteurDTO;
import com.example.bibliotheque.services.AuteurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/auteurs")
public class AuteurController {

    @Autowired
    private AuteurService auteurService;

    @PostMapping
    public ResponseEntity<AuteurDTO> create(@RequestBody AuteurDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(auteurService.save(dto));
    }

    @GetMapping
    public ResponseEntity<List<AuteurDTO>> getAll() {
        return ResponseEntity.ok(auteurService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuteurDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(auteurService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuteurDTO> update(@PathVariable Long id, @RequestBody AuteurDTO dto) {
        return ResponseEntity.ok(auteurService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        auteurService.delete(id);
        return ResponseEntity.noContent().build();
    }
}