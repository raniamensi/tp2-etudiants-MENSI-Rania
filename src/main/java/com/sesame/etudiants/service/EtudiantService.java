
package com.sesame.etudiants.service;

import com.sesame.etudiants.model.Etudiant;
import com.sesame.etudiants.repository.EtudiantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {

    private final EtudiantRepository repository;

    public EtudiantService(EtudiantRepository repository) {
        this.repository = repository;
    }

    public List<Etudiant> lister() {
        return repository.findAll();
    }

    public Etudiant trouver(Long id) {
        return repository.findById(id);
    }

    public List<Etudiant> rechercherParFiliere(String filiere) {
        return repository.findByFiliere(filiere);
    }

    public Etudiant creer(Etudiant etudiant) {

        if (etudiant.getNom() == null ||
                etudiant.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le nom de l'etudiant est obligatoire");
        }

        if (etudiant.getEmail() == null ||
                etudiant.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "L'email de l'etudiant est obligatoire");
        }

        return repository.save(etudiant);
    }

    public boolean supprimer(Long id) {
        return repository.deleteById(id);
    }
}