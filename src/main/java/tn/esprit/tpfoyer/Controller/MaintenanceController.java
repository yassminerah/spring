package tn.esprit.tpfoyer.Controller;

import org.springframework.format.annotation.DateTimeFormat;
import java.util.List;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entities.Maintenance;
import tn.esprit.tpfoyer.service.interfaces.IMaintenanceService;

import java.util.Set;

@RestController
@RequestMapping("maintenance")
@AllArgsConstructor
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @PostMapping("/ajouter")
    public Maintenance ajouterMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.addMaintenance(maintenance);
    }

    @PutMapping("/modifier")
    public Maintenance modifierMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.updateMaintenance(maintenance);
    }

    @DeleteMapping("/supprimer/{id}")
    public void supprimerMaintenance(@PathVariable("id") Long id) {
        maintenanceService.deleteMaintenance(id);
    }

    @GetMapping("/{id}")
    public Maintenance getMaintenanceById(@PathVariable("id") Long id) {
        return maintenanceService.getMaintenanceById(id);
    }

    @GetMapping("/all")
    public Set<Maintenance> getAllMaintenances() {
        return maintenanceService.getAllMaintenances();
    }

    @GetMapping("/fin-entre/{debut}/{fin}")
    public List<Maintenance> getMaintenancesFinEntre(
            @PathVariable("debut") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @PathVariable("fin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return maintenanceService.getMaintenancesFinEntre(debut, fin);
    }
}
