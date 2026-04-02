package com.example.gestionvol.repository;

import com.example.gestionvol.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
