package tn.esprit.tpfoyer.service.impl;

import tn.esprit.tpfoyer.repository.EquipementRepository;
import tn.esprit.tpfoyer.repository.AgenceRepository;
import tn.esprit.tpfoyer.entities.enums.StatutVehicule;
import tn.esprit.tpfoyer.entities.enums.CategorieVehicule;
import tn.esprit.tpfoyer.entities.Equipement;
import tn.esprit.tpfoyer.entities.Agence;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entities.Vehicule;
import tn.esprit.tpfoyer.repository.VehiculeRepository;
import tn.esprit.tpfoyer.service.interfaces.IVehiculeService;

import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private VehiculeRepository vehiculeRepository;
    private AgenceRepository agenceRepository;
    private EquipementRepository equipementRepository;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Set<Vehicule> getAllVehicules() {
        return new HashSet<>(vehiculeRepository.findAll());
    }

    // ---------- Affectations ----------

    // Scenario 2 : rattacher un vehicule a une agence
    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    // Scenario 3 : installer un equipement (ex. siege bebe) sur le vehicule
    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable : " + idEquipement));
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    // Scenario 3 : retirer l'equipement du vehicule au retour
    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable : " + idVehicule));
        vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(idEquipement));
        return vehiculeRepository.save(vehicule);
    }

    // ---------- Recherches (keywords) ----------

    @Override
    public List<Vehicule> getVehiculesByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculesDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getVehiculesByMarqueContaining(String chaine) {
        return vehiculeRepository.findByMarqueContaining(chaine);
    }

    @Override
    public List<Vehicule> getVehiculesByModeleStartingWith(String chaine) {
        return vehiculeRepository.findByModeleStartingWith(chaine);
    }

    @Override
    public List<Vehicule> getVehiculesTarifSuperieurA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> getVehiculesTarifInferieurA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    @Override
    public List<Vehicule> getVehiculesTarifSuperieurOuEgalA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    @Override
    public List<Vehicule> getVehiculesByMarqueDisponibles(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @Override
    public List<Vehicule> getVehiculesByMarqueEtTarifInferieurA(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    @Override
    public List<Vehicule> getVehiculesDisponiblesTriesParTarifCroissant() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getVehiculesTriesParTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }
}
