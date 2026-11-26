package tn.esprit.tpfoyer.repository;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpfoyer.entities.Maintenance;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);  // 16
}
