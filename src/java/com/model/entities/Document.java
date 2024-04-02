package com.model.entities;

import com.model.entities.Utilisateur;
import java.util.Date;

public class Document {
    private int id;
    private String titre;
    private String description;
    private String chemin;
    private String type;
    private Date dateDenvoie;
    private Utilisateur expediteur;
    private Utilisateur destinataire;

    public Document() {
    }

    public Document(int id, String titre, String description, String chemin, String type, Date dateDenvoie, Utilisateur expediteur, Utilisateur destinataire) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.chemin = chemin;
        this.type = type;
        this.dateDenvoie = dateDenvoie;
        this.expediteur = expediteur;
        this.destinataire = destinataire;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getChemin() {
        return chemin;
    }

    public void setChemin(String chemin) {
        this.chemin = chemin;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Date getDateDenvoie() {
        return dateDenvoie;
    }

    public void setDateDenvoie(Date dateDenvoie) {
        this.dateDenvoie = dateDenvoie;
    }

    public Utilisateur getExpediteur() {
        return expediteur;
    }

    public void setExpediteur(Utilisateur expediteur) {
        this.expediteur = expediteur;
    }

    public Utilisateur getDestinataire() {
        return destinataire;
    }

    public void setDestinataire(Utilisateur destinataire) {
        this.destinataire = destinataire;
    }
}
