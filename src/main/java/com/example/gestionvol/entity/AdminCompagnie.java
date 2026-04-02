package com.example.gestionvol.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class AdminCompagnie extends Utilisateur {
    private String nom;

    @OneToMany(mappedBy = "adminCompagnie")
    private List<Compagnie> compagnies;
}
