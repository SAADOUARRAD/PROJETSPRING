package com.example.gestionvol.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Avion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numAvion;
    private String modele;
    private Integer capacite;
}
