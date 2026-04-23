package com.example.bibliotheque.controllers;

import com.example.bibliotheque.dto.LivreDTO;
import com.example.bibliotheque.services.LivreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    @Autowired
    private LivreService livreService;

    @PostMapping
    public ResponseEntity<LivreDTO> create(@RequestBody LivreDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(livreService.save(dto));
    }

    @GetMapping
    public ResponseEntity<List<LivreDTO>> getAll() {
        return ResponseEntity.ok(livreService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivreDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(livreService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivreDTO> update(@PathVariable Long id, @RequestBody LivreDTO dto) {
        return ResponseEntity.ok(livreService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        livreService.delete(id);
        return ResponseEntity.noContent().build();
    }
}