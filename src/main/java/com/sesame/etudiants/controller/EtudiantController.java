package com.sesame.etudiants.controller;

import com.sesame.etudiants.model.Etudiant;
import com.sesame.etudiants.service.EtudiantService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantService service;

    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Etudiant>> lister(
            @RequestParam(required = false) String filiere) {

        List<Etudiant> resultat;

        if (filiere == null || filiere.trim().isEmpty()) {
            resultat = service.lister();
        } else {
            resultat = service.rechercherParFiliere(filiere);
        }

        return ResponseEntity.ok(resultat);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> trouver(@PathVariable Long id) {

        Etudiant etudiant = service.trouver(id);

        if (etudiant == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(etudiant);
    }

    @PostMapping
    public ResponseEntity<?> creer(@RequestBody Etudiant etudiant) {

        try {
            Etudiant nouveau = service.creer(etudiant);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(nouveau);

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {

        boolean supprime = service.supprimer(id);

        if (!supprime) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}