package tn.esprit.tpfoyer.repository;

import tn.esprit.tpfoyer.entities.enums.StatutVehicule;
import tn.esprit.tpfoyer.entities.enums.CategorieVehicule;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpfoyer.entities.Vehicule;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Partie I
    List<Vehicule> findByMarque(String marque);                              // 1
    List<Vehicule> findByCategorie(CategorieVehicule categorie);             // 2
    List<Vehicule> findByStatut(StatutVehicule statut);                      // 3

    // Partie II
    List<Vehicule> findByMarqueContaining(String chaine);                    // 5
    List<Vehicule> findByModeleStartingWith(String chaine);                  // 6

    // Partie III
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);       // 8
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);          // 9
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);  // 10

    // Partie IV
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);                 // 11
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);      // 12
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);     // 13

    // Partie VI
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);  // 17
    List<Vehicule> findAllByOrderByTarifJournalierDesc();                          // 18
}
