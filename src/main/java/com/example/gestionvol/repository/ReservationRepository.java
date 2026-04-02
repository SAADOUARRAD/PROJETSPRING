package com.example.gestionvol.repository;

import com.example.gestionvol.entity.Reservation;
import com.example.gestionvol.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClient(Client client);
}
