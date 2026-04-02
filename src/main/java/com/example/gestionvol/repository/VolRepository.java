package com.example.gestionvol.repository;

import com.example.gestionvol.entity.Vol;
import com.example.gestionvol.entity.Aéroport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Date;
import java.util.List;

public interface VolRepository extends JpaRepository<Vol, Long> {
    List<Vol> findByDépartAndArrivéeAndDateDepartAfter(Aéroport départ, Aéroport arrivée, Date date);
}
