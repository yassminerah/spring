package tn.esprit.tpfoyer.service.interfaces;

import tn.esprit.tpfoyer.entities.enums.CategorieVehicule;
import java.util.List;
import java.math.BigDecimal;
import tn.esprit.tpfoyer.entities.Vehicule;

import java.util.Set;

public interface IVehiculeService {
    Vehicule addVehicule(Vehicule vehicule);

    Vehicule updateVehicule(Vehicule vehicule);

    void deleteVehicule(Long id);

    Vehicule getVehiculeById(Long id);

    Set<Vehicule> getAllVehicules();

    // Affectations
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Recherches (keywords)
    List<Vehicule> getVehiculesByMarque(String marque);
    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculesDisponibles();
    List<Vehicule> getVehiculesByMarqueContaining(String chaine);
    List<Vehicule> getVehiculesByModeleStartingWith(String chaine);
    List<Vehicule> getVehiculesTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifInferieurA(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifSuperieurOuEgalA(BigDecimal tarif);
    List<Vehicule> getVehiculesByMarqueDisponibles(String marque);
    List<Vehicule> getVehiculesSuvOuBerline();
    List<Vehicule> getVehiculesByMarqueEtTarifInferieurA(String marque, BigDecimal tarif);
    List<Vehicule> getVehiculesDisponiblesTriesParTarifCroissant();
    List<Vehicule> getVehiculesTriesParTarifDecroissant();
}
