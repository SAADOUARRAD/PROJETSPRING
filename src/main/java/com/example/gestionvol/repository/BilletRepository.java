package com.example.gestionvol.repository;

import com.example.gestionvol.entity.Billet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BilletRepository extends JpaRepository<Billet, Long> {
}
