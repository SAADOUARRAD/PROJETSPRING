package com.example.gestionvol.repository;

import com.example.gestionvol.entity.Aéroport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AéroportRepository extends JpaRepository<Aéroport, Long> {
    Optional<Aéroport> findByNum(String num);
}
