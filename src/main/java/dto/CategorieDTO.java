package com.example.bibliotheque.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategorieDTO {
    private Long id;
    private String nom;
}