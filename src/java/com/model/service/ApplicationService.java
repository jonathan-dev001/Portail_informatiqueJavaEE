/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.model.service;

/**
 *
 * @author jonat
 */
import com.model.dao.ApplicationDao;
import com.model.entities.Document;
import com.model.entities.Projet;
import com.model.entities.Role;
import com.model.entities.Utilisateur;
import java.util.List;

public class ApplicationService {

    private final ApplicationDao dao;

    public ApplicationService(ApplicationDao dao) {
        this.dao = dao;
    }

    public List<Utilisateur> afficherLesUtilisateurs() {
        return dao.findAll();
    }

    public List<Role> afficherLesRoles() {
        return dao.findAllRoles();
    }

    public Utilisateur chercherUtilisateurParNom(String nom) {
        return dao.findByName(nom);
    }

    public Utilisateur chercherUtilisateurParID(int id) {
        return dao.findById(id);
    }

    public Utilisateur chercherUtilisateurParEmail(String email) {
        return dao.findByEmail(email);
    }

    public List<Utilisateur> trierUtilisateursParRole(String nomRole) {
        return dao.findAllUsersByRole(nomRole);
    }

    public Utilisateur verifierEmailMotDePasse(String email, String motDePasse) {
        return dao.existsByEmailAndPassword(email, motDePasse);
    }
    
    public boolean ajouterUnUtilisateurAvecUnRole(Utilisateur utilisateur, String nomRole) {
            return dao.create(utilisateur, nomRole);
    }
    
    public boolean supprimerUnUtilisateur(int id) {
            return dao.delete(id);
    }
    
    public boolean UpdateUnUtilisateur(Utilisateur utilisateur) {
            return dao.update(utilisateur);
    }

    public void ajouterDocument(Document document) {
        dao.ajouterDocument(document);
    }
    
    public void ajouterProjet(Projet projet) {
        dao.ajouterProjet(projet);
    }
    
    public List<Document> afficherLesDocuments() {
        return dao.findAllDocuments();
    }
    
    public List<Projet> afficherLesProjets() {
        return dao.findAllProjet();
    }

    

}
