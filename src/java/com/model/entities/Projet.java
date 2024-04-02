/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.model.entities;

/**
 *
 * @author patel
 */
public class Projet {

    private int id;
    private String description;
    private String chemin;
    private int expediteur_id;

    public Projet() {
    }

    public Projet(String description, String chemin, int expediteur_id) {
        this.description = description;
        this.chemin = chemin;
        this.expediteur_id = expediteur_id;
    }

    public Projet(int id, String description, String chemin, int expediteur_id) {
        this.id = id;
        this.description = description;
        this.chemin = chemin;
        this.expediteur_id = expediteur_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getExpediteur_id() {
        return expediteur_id;
    }

    public void setExpediteur_id(int expediteur_id) {
        this.expediteur_id = expediteur_id;
    }

    public String getChemin() {
        return chemin;
    }

    public void setChemin(String chemin) {
        this.chemin = chemin;
    }

    @Override
    public String toString() {
        return "Projet{" + "id=" + id + ", description=" + description + ", chemin=" + chemin + ", expediteur_id=" + expediteur_id + '}';
    }

}
