package tn.esprit.tpfoyer.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpfoyer.entities.Agence;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByVille(String ville);          // 4
    List<Agence> findByNomEndingWith(String chaine); // 7
}
