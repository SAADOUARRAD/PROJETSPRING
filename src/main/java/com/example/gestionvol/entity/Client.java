package com.example.gestionvol.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Client extends Utilisateur {
    private String numeroPasport;
    private String nationalite;
    private String telephone;
    private String adresse;
    private String nomPassager;

    @OneToMany(mappedBy = "client")
    private List<Reservation> reservations;
}
