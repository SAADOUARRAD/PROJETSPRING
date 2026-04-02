package com.example.gestionvol.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Reservation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date dateReservation;

    private String statutReservation;

    @ManyToOne
    private Client client;

    @ManyToOne
    private Vol vol;

    @OneToOne
    private Tarif tarif;

    @OneToOne
    private Siège siège;

    @OneToOne
    private Bagage bagage;

    @OneToOne
    private Billet billet;

    @OneToOne(mappedBy = "reservation")
    private Paiement paiement;
}
