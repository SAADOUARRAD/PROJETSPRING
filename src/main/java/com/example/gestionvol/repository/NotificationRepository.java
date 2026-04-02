package com.example.gestionvol.repository;

import com.example.gestionvol.entity.Notification;
import com.example.gestionvol.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUtilisateur(Utilisateur utilisateur);
}
