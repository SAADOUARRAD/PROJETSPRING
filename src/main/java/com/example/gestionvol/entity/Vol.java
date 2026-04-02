package com.example.gestionvol.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import java.util.List;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Vol {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numVol;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateDepart;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateArrivee;

    private Double prix;

    @ManyToOne
    private Compagnie compagnie;

    @ManyToOne
    private Aéroport départ;

    @ManyToOne
    private Aéroport arrivée;

    @ManyToOne
    private Avion avion;

    @OneToMany(mappedBy = "vol")
    private List<Escale> escales;

    @OneToMany(mappedBy = "vol")
    private List<Siège> sièges;
}
