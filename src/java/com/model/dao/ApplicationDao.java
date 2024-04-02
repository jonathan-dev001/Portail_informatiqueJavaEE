/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.model.dao;

import com.model.entities.Document;
import com.model.entities.Projet;
import com.model.entities.Role;
import com.model.entities.Utilisateur;
import java.util.List;

/**
 *
 * @author jonat
 */
public interface ApplicationDao {

    List<Utilisateur> findAll();

    Utilisateur findById(int id);

    Utilisateur findByName(String nom);

    Utilisateur findByEmail(String email);

    Utilisateur existsByEmailAndPassword(String email, String motDePasse);

    List<Role> findAllRoles();

    Role findRoleByName(String nomRole);

    boolean delete(int id);

    boolean create(Utilisateur utilisateur, String nomRole);

    boolean update(Utilisateur utilisateur);

    List<Utilisateur> findAllUsersByRole(String nomRole);

    void ajouterDocument(Document document);
    
    List<Document> findAllDocuments();
    
    void ajouterProjet(Projet projet);
    
     List<Projet> findAllProjet();


}
