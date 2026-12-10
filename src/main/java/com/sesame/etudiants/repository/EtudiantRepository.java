package com.sesame.etudiants.repository;

import com.sesame.etudiants.model.Etudiant;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class EtudiantRepository {

    private final List<Etudiant> etudiants = new ArrayList<>();

    private Long compteur = 4L;

    public EtudiantRepository() {
        etudiants.add(new Etudiant(1L, "Amine",
                "amine@sesame.tn", "Informatique"));

        etudiants.add(new Etudiant(2L, "Salma",
                "salma@sesame.tn", "Gestion"));

        etudiants.add(new Etudiant(3L, "Nour",
                "nour@sesame.tn", "Informatique"));
    }

    public List<Etudiant> findAll() {
        return etudiants;
    }

    public Etudiant findById(Long id) {
        return etudiants.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Etudiant> findByFiliere(String filiere) {
        return etudiants.stream()
                .filter(e -> e.getFiliere().equalsIgnoreCase(filiere))
                .collect(Collectors.toList());
    }

    public Etudiant save(Etudiant etudiant) {
        etudiant.setId(compteur++);
        etudiants.add(etudiant);
        return etudiant;
    }

    public boolean deleteById(Long id) {
        Etudiant etudiant = findById(id);

        if (etudiant == null) {
            return false;
        }

        etudiants.remove(etudiant);
        return true;
    }
}