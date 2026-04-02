package com.example.gestionvol.repository;

import com.example.gestionvol.entity.Siège;
import com.example.gestionvol.entity.Vol;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SiègeRepository extends JpaRepository<Siège, Long> {
    List<Siège> findByVolAndEstDisponibleTrueOrderByNumSiegeAsc(Vol vol);
}
