package tn.esprit.tpfoyer.service.impl;

import tn.esprit.tpfoyer.repository.AgenceRepository;
import tn.esprit.tpfoyer.entities.Agence;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entities.Employe;
import tn.esprit.tpfoyer.repository.EmployeRepository;
import tn.esprit.tpfoyer.service.interfaces.IEmployeService;

import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private EmployeRepository employeRepository;
    private AgenceRepository agenceRepository;

    @Override
    public Employe addEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public Employe updateEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public void deleteEmploye(Long id) {
        employeRepository.deleteById(id);
    }

    @Override
    public Employe getEmployeById(Long id) {
        return employeRepository.findById(id).orElse(null);
    }

    @Override
    public Set<Employe> getAllEmployes() {
        return new HashSet<>(employeRepository.findAll());
    }

    // Scenario 1 : retirer l'employe de son agence
    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new EntityNotFoundException("Employe introuvable : " + idEmploye));
        employe.setAgence(null);
        return employeRepository.save(employe);
    }

    // Scenario 1 : affecter l'employe a une agence (une seule agence a la fois)
    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new EntityNotFoundException("Employe introuvable : " + idEmploye));
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable : " + idAgence));

        if (employe.getAgence() != null) {
            throw new IllegalStateException(
                    "L'employe " + idEmploye + " est deja affecte a une agence : desaffectez-le d'abord.");
        }
        employe.setAgence(agence);
        return employeRepository.save(employe);
    }
}
