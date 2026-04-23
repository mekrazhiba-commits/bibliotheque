package com.example.bibliotheque.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EditeurDTO {
    private Long id;
    private String nom;
    private String adresse;
}