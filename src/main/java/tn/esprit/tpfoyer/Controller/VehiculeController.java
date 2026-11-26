package tn.esprit.tpfoyer.Controller;

import tn.esprit.tpfoyer.entities.enums.CategorieVehicule;
import java.util.List;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entities.Vehicule;
import tn.esprit.tpfoyer.service.interfaces.IVehiculeService;

import java.util.Set;

@RestController
@RequestMapping("vehicule")
@AllArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping("/ajouter")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @PutMapping("/modifier")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/supprimer/{id}")
    public void supprimerVehicule(@PathVariable("id") Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable("id") Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @GetMapping("/all")
    public Set<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }

    // ---------- Affectations ----------
    @PutMapping("/affecter/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable("idVehicule") Long idVehicule,
                                     @PathVariable("idAgence") Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/affecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                       @PathVariable("idEquipement") Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                          @PathVariable("idEquipement") Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ---------- Recherches (keywords) ----------
    @GetMapping("/marque/{marque}")                                   // 1
    public List<Vehicule> getByMarque(@PathVariable("marque") String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }

    @GetMapping("/categorie/{categorie}")                             // 2
    public List<Vehicule> getByCategorie(@PathVariable("categorie") CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    @GetMapping("/disponibles")                                       // 3
    public List<Vehicule> getDisponibles() {
        return vehiculeService.getVehiculesDisponibles();
    }

    @GetMapping("/marque-contient/{chaine}")                          // 5
    public List<Vehicule> getByMarqueContaining(@PathVariable("chaine") String chaine) {
        return vehiculeService.getVehiculesByMarqueContaining(chaine);
    }

    @GetMapping("/modele-commence-par/{chaine}")                      // 6
    public List<Vehicule> getByModeleStartingWith(@PathVariable("chaine") String chaine) {
        return vehiculeService.getVehiculesByModeleStartingWith(chaine);
    }

    @GetMapping("/tarif-superieur/{tarif}")                           // 8
    public List<Vehicule> getTarifSuperieur(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurA(tarif);
    }

    @GetMapping("/tarif-inferieur/{tarif}")                           // 9
    public List<Vehicule> getTarifInferieur(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifInferieurA(tarif);
    }

    @GetMapping("/tarif-superieur-egal/{tarif}")                      // 10
    public List<Vehicule> getTarifSuperieurEgal(@PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurOuEgalA(tarif);
    }

    @GetMapping("/marque/{marque}/disponibles")                       // 11
    public List<Vehicule> getByMarqueDisponibles(@PathVariable("marque") String marque) {
        return vehiculeService.getVehiculesByMarqueDisponibles(marque);
    }

    @GetMapping("/suv-ou-berline")                                    // 12
    public List<Vehicule> getSuvOuBerline() {
        return vehiculeService.getVehiculesSuvOuBerline();
    }

    @GetMapping("/marque/{marque}/tarif-inferieur/{tarif}")           // 13
    public List<Vehicule> getByMarqueEtTarifInferieur(@PathVariable("marque") String marque,
                                                      @PathVariable("tarif") BigDecimal tarif) {
        return vehiculeService.getVehiculesByMarqueEtTarifInferieurA(marque, tarif);
    }

    @GetMapping("/disponibles/tri-tarif-croissant")                   // 17
    public List<Vehicule> getDisponiblesTriesCroissant() {
        return vehiculeService.getVehiculesDisponiblesTriesParTarifCroissant();
    }

    @GetMapping("/tri-tarif-decroissant")                             // 18
    public List<Vehicule> getTriesDecroissant() {
        return vehiculeService.getVehiculesTriesParTarifDecroissant();
    }
}
