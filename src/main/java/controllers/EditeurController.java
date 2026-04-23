package com.example.bibliotheque.controllers;

import com.example.bibliotheque.dto.EditeurDTO;
import com.example.bibliotheque.services.EditeurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/editeurs")
public class EditeurController {

    @Autowired
    private EditeurService editeurService;

    @PostMapping
    public ResponseEntity<EditeurDTO> create(@RequestBody EditeurDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(editeurService.save(dto));
    }

    @GetMapping
    public ResponseEntity<List<EditeurDTO>> getAll() {
        return ResponseEntity.ok(editeurService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EditeurDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(editeurService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EditeurDTO> update(@PathVariable Long id, @RequestBody EditeurDTO dto) {
        return ResponseEntity.ok(editeurService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        editeurService.delete(id);
        return ResponseEntity.noContent().build();
    }
}