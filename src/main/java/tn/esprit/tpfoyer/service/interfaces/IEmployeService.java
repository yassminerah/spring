package tn.esprit.tpfoyer.service.interfaces;

import tn.esprit.tpfoyer.entities.Employe;

import java.util.Set;

public interface IEmployeService {
    Employe addEmploye(Employe employe);

    Employe updateEmploye(Employe employe);

    void deleteEmploye(Long id);

    Employe getEmployeById(Long id);

    Set<Employe> getAllEmployes();

    Employe desaffecterEmploye(Long idEmploye);

    Employe affecterEmploye(Long idEmploye, Long idAgence);
}
