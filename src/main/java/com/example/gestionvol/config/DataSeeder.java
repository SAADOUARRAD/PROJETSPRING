package com.example.gestionvol.config;

import com.example.gestionvol.entity.*;
import com.example.gestionvol.repository.*;
import com.example.gestionvol.service.FlightService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final AirportRepository airportRepository;
    private final AircraftRepository aircraftRepository;
    private final FlightRepository flightRepository;
    private final FlightService flightService;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            log.info("Données déjà présentes, seed ignoré.");
            return;
        }

        log.info("Initialisation des données...");

        // ========== Utilisateurs ==========
        User admin = User.builder()
                .prenom("Admin").nom("Système")
                .email("admin@gestionvol.fr")
                .motDePasse(passwordEncoder.encode("admin123"))
                .role(Role.ADMIN).telephone("0600000001").build();

        User user = User.builder()
                .prenom("Jean").nom("Dupont")
                .email("user@gestionvol.fr")
                .motDePasse(passwordEncoder.encode("user123"))
                .role(Role.USER).telephone("0600000002").build();

        userRepository.save(admin);
        userRepository.save(user);

        // ========== Aéroports ==========
        Airport cdg = save(Airport.builder().code("CDG").nom("Charles de Gaulle").ville("Paris").pays("France").build());
        Airport jfk = save(Airport.builder().code("JFK").nom("John F. Kennedy").ville("New York").pays("États-Unis").build());
        Airport lhr = save(Airport.builder().code("LHR").nom("Heathrow").ville("Londres").pays("Royaume-Uni").build());
        Airport dxb = save(Airport.builder().code("DXB").nom("Dubai International").ville("Dubaï").pays("Émirats Arabes Unis").build());
        Airport cmn = save(Airport.builder().code("CMN").nom("Mohammed V").ville("Casablanca").pays("Maroc").build());
        Airport ist = save(Airport.builder().code("IST").nom("Istanbul Airport").ville("Istanbul").pays("Turquie").build());

        // ========== Avions ==========
        Aircraft a320 = aircraftRepository.save(Aircraft.builder()
                .modele("Airbus A320").siegesEconomie(120).siegesAffaires(20).siegesPremiereClasse(0).build());
        Aircraft b777 = aircraftRepository.save(Aircraft.builder()
                .modele("Boeing 777").siegesEconomie(200).siegesAffaires(40).siegesPremiereClasse(14).build());

        // ========== Vols ==========
        LocalDateTime base = LocalDateTime.now().plusDays(5).withHour(8).withMinute(0).withSecond(0);

        creerVol("AF001", cdg, jfk, base, base.plusHours(8), new BigDecimal("450"), new BigDecimal("1200"), new BigDecimal("3500"), b777);
        creerVol("AF002", jfk, cdg, base.plusDays(1).withHour(14), base.plusDays(1).withHour(14).plusHours(7), new BigDecimal("470"), new BigDecimal("1300"), new BigDecimal("3800"), b777);
        creerVol("BA101", lhr, cdg, base.plusDays(2).withHour(6), base.plusDays(2).withHour(6).plusMinutes(90), new BigDecimal("180"), new BigDecimal("450"), null, a320);
        creerVol("EK201", dxb, cdg, base.plusDays(3).withHour(2), base.plusDays(3).withHour(2).plusHours(7), new BigDecimal("520"), new BigDecimal("1400"), new BigDecimal("4200"), b777);
        creerVol("AT500", cmn, cdg, base.withHour(10), base.withHour(10).plusHours(3).plusMinutes(30), new BigDecimal("250"), new BigDecimal("600"), null, a320);
        creerVol("AT501", cdg, cmn, base.plusDays(4).withHour(15), base.plusDays(4).withHour(15).plusHours(3).plusMinutes(30), new BigDecimal("240"), new BigDecimal("580"), null, a320);
        creerVol("TK800", ist, cdg, base.plusDays(2).withHour(9), base.plusDays(2).withHour(9).plusHours(4), new BigDecimal("290"), new BigDecimal("700"), null, a320);
        creerVol("AF010", cdg, lhr, base.plusDays(1).withHour(7), base.plusDays(1).withHour(7).plusMinutes(80), new BigDecimal("150"), new BigDecimal("380"), null, a320);
        creerVol("EK202", cdg, dxb, base.plusDays(5).withHour(22), base.plusDays(5).withHour(22).plusHours(6).plusMinutes(30), new BigDecimal("500"), new BigDecimal("1350"), new BigDecimal("4000"), b777);
        creerVol("AT502", cmn, jfk, base.plusDays(6).withHour(11), base.plusDays(6).withHour(11).plusHours(9), new BigDecimal("600"), new BigDecimal("1500"), null, b777);

        log.info("✅ Données initialisées avec succès !");
        log.info("👤 Admin: admin@gestionvol.fr / admin123");
        log.info("👤 User:  user@gestionvol.fr  / user123");
    }

    private Airport save(Airport a) {
        return airportRepository.existsByCode(a.getCode()) ? airportRepository.findByCode(a.getCode()).get() : airportRepository.save(a);
    }

    private void creerVol(String numero, Airport depart, Airport arrivee,
                          LocalDateTime dateDepart, LocalDateTime dateArrivee,
                          BigDecimal prixEco, BigDecimal prixBiz, BigDecimal prixFirst,
                          Aircraft avion) {
        if (flightRepository.findAll().stream().anyMatch(f -> f.getNumeroVol().equals(numero))) return;

        Flight vol = Flight.builder()
                .numeroVol(numero)
                .aeroportDepart(depart)
                .aeroportArrivee(arrivee)
                .dateDepart(dateDepart)
                .dateArrivee(dateArrivee)
                .prixEconomie(prixEco)
                .prixAffaires(prixBiz)
                .prixPremiereClasse(prixFirst)
                .statut(FlightStatus.PROGRAMME)
                .avion(avion)
                .build();

        flightService.sauvegarder(vol);
    }
}
