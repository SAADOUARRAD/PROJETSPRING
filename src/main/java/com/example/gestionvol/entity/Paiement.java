package com.example.gestionvol.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Paiement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double montant;
    private String statutPayment;

    @Temporal(TemporalType.TIMESTAMP)
    private Date datePayment;

    private String methodePayment;

    @OneToOne
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;
}
