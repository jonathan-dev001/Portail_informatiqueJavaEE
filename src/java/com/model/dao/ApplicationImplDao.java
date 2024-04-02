/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.model.dao;

import com.model.entities.Document;
import com.model.entities.Projet;
import com.model.entities.Role;
import com.model.entities.Utilisateur;
import com.model.singleton.ConnexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author jonat
 */
public class ApplicationImplDao implements ApplicationDao {

    private static final String SQL_SELECT_UTILISATEURS = "SELECT * FROM utilisateur";
    private static final String SQL_SELECT_UTILISATEUR_PAR_ID = "SELECT * FROM utilisateur WHERE id = ?";
    private static final String SQL_SELECT_UTILISATEUR_PAR_NOM = "SELECT * FROM utilisateur WHERE nom = ?";
    private static final String SQL_SELECT_UTILISATEUR_PAR_EMAIL = "SELECT * FROM utilisateur WHERE email = ?";
    private static final String SQL_CONNEXION_PAR_EMAIL_AND_PASSWORD = "SELECT u.*, r.nom AS role_nom FROM utilisateur u INNER JOIN role r ON u.role_id = r.id WHERE email = ? AND mot_de_passe = ?";
    private static final String SQL_SELECT_ROLES = "SELECT * FROM role ";
    private static final String SQL_SELECT_UTILISATEURS_PAR_ROLE = "SELECT * FROM utilisateur JOIN role ON utilisateur.role_id = role.id WHERE role.nom = ?";
    private static final String SQL_DELETE_UTILISATEUR_PAR_ID = "DELETE FROM utilisateur WHERE id = ?";
    private static final String SQL_INSERT_UTILISATEUR = "INSERT INTO utilisateur(email, nom, prenom, password) VALUES (?, ?, ?, ?)";
    private static final String SQL_UPDATE_UTILISATEUR = "UPDATE utilisateur SET email = ?, mot_de_passe = ? WHERE id = ?";
    private static final String INSERT_DOCUMENT_QUERY = "INSERT INTO document (titre, description, chemin, type, date_envoi, expediteur_id, destinataire_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_SELECT_ROLE_ID_BY_NOM = "SELECT id FROM role WHERE nom = ?";
    private static final String SQL_SELECT_ALL_DOCUMENTS = "SELECT * FROM document";
    private static final String SQL_INSERT_PROJET = "INSERT INTO projet (description, chemin, expediteur_id) VALUES (?, ?, ?)";
    private static final String SQL_SELECT_PROJETS = "SELECT * FROM projet";

    @Override
    public List<Utilisateur> findAll() {
        // Initialise une liste pour stocker les utilisateurs récupérés de la base de données
        List<Utilisateur> listeUtilisateurs = new ArrayList<>();

        try {
            // Établissement d'une connexion à la base de données et préparation de la requête SQL pour récupérer tous les utilisateurs
            try (Connection connection = ConnexionDB.getConnection(); PreparedStatement ps = connection.prepareStatement(SQL_SELECT_UTILISATEURS); ResultSet result = ps.executeQuery()) {

                // Parcours des résultats obtenus de la requête SQL
                while (result.next()) {
                    // Création d'un nouvel objet Utilisateur pour chaque enregistrement dans la base de données
                    Utilisateur utilisateur = new Utilisateur();

                    // Récupération des attributs de l'utilisateur à partir du résultat de la requête
                    utilisateur.setId(result.getInt("id"));
                    utilisateur.setEmail(result.getString("email"));
                    utilisateur.setNom(result.getString("nom"));
                    utilisateur.setPrenom(result.getString("prenom"));
                    utilisateur.setMotDePasse(result.getString("mot_de_passe"));
                    listeUtilisateurs.add(utilisateur);
                }
            }
        } catch (SQLException ex) {
            // En cas d'erreur lors de l'exécution de la requête SQL ou de la manipulation des résultats, une exception est attrapée
            // et un message d'erreur est enregistré dans les logs avec une indication du problème
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la récupération des utilisateurs", ex);
        } finally {
            // Fermeture de la connexion à la base de données dans tous les cas (même en cas d'exception)
            ConnexionDB.closeConnection();
        }

        // Retourne la liste des utilisateurs récupérés de la base de données
        return listeUtilisateurs;
    }

    @Override
    public Utilisateur findById(int id) {
        Utilisateur utilisateur = null;
        try {
            // Initialise une requête préparée basée sur la connexion à la base de données
            // La requête SQL pour récupérer un utilisateur par son ID est utilisée pour construire l'objet PreparedStatement
            PreparedStatement ps = ConnexionDB.getConnection().prepareStatement(SQL_SELECT_UTILISATEUR_PAR_ID);

            // Initialise la valeur de l'ID dans la requête SQL
            ps.setInt(1, id);

            // Exécution de la requête SQL et récupération des résultats dans un objet ResultSet
            ResultSet result = ps.executeQuery();

            // Parcours des résultats retournés par la requête SQL
            // Si des enregistrements sont trouvés, un nouvel objet Utilisateur est créé avec les données récupérées
            while (result.next()) {
                utilisateur = new Utilisateur();
                utilisateur.setId(result.getInt("id"));
                utilisateur.setEmail(result.getString("email"));
                utilisateur.setNom(result.getString("nom"));
                utilisateur.setPrenom(result.getString("prenom"));

            }
        } catch (SQLException ex) {
            // En cas d'erreur lors de l'exécution de la requête SQL, une exception est attrapée
            // Un message d'erreur est enregistré dans les logs avec une indication du problème
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la recherche de l'utilisateur par ID", ex);
        } finally {
            // Fermeture de toutes les ressources ouvertes, y compris la connexion à la base de données
            ConnexionDB.closeConnection();
        }

        // Retourne l'utilisateur trouvé ou null s'il n'existe pas
        return utilisateur;
    }

    @Override
    public Utilisateur findByName(String nom) {
        Utilisateur utilisateur = null;
        try {
            // Initialise une requête préparée basée sur la connexion à la base de données
            // La requête SQL pour récupérer un utilisateur par son nom est utilisée pour construire l'objet PreparedStatement
            PreparedStatement ps = ConnexionDB.getConnection().prepareStatement(SQL_SELECT_UTILISATEUR_PAR_NOM);

            // Initialise la valeur du nom dans la requête SQL
            ps.setString(1, nom);

            // Exécution de la requête SQL et récupération des résultats dans un objet ResultSet
            ResultSet result = ps.executeQuery();

            // Parcours des résultats retournés par la requête SQL
            // Si des enregistrements sont trouvés, un nouvel objet Utilisateur est créé avec les données récupérées
            while (result.next()) {
                utilisateur = new Utilisateur();
                utilisateur.setId(result.getInt("id"));
                utilisateur.setEmail(result.getString("email"));
                utilisateur.setNom(result.getString("nom"));
                utilisateur.setPrenom(result.getString("prenom"));
            }
        } catch (SQLException ex) {
            // En cas d'erreur lors de l'exécution de la requête SQL, une exception est attrapée
            // Un message d'erreur est enregistré dans les logs avec une indication du problème
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la recherche de l'utilisateur par nom", ex);
        } finally {
            // Fermeture de toutes les ressources ouvertes, y compris la connexion à la base de données
            ConnexionDB.closeConnection();
        }

        // Retourne l'utilisateur trouvé ou null s'il n'existe pas
        return utilisateur;
    }

    @Override
    public Utilisateur findByEmail(String email) {
        Utilisateur utilisateur = null;
        try {
            // Initialise une requête préparée basée sur la connexion à la base de données
            // La requête SQL pour récupérer un utilisateur par son adresse email est utilisée pour construire l'objet PreparedStatement
            PreparedStatement ps = ConnexionDB.getConnection().prepareStatement(SQL_SELECT_UTILISATEUR_PAR_EMAIL);

            // Initialise la valeur de l'email dans la requête SQL
            ps.setString(1, email);

            // Exécution de la requête SQL et récupération des résultats dans un objet ResultSet
            ResultSet result = ps.executeQuery();

            // Parcours des résultats retournés par la requête SQL
            // Si des enregistrements sont trouvés, un nouvel objet Utilisateur est créé avec les données récupérées
            while (result.next()) {
                utilisateur = new Utilisateur();
                utilisateur.setId(result.getInt("id"));
                utilisateur.setEmail(result.getString("email"));
                utilisateur.setNom(result.getString("nom"));
                utilisateur.setPrenom(result.getString("prenom"));
                utilisateur.setMotDePasse(result.getString("motDePasse"));
            }
        } catch (SQLException ex) {
            // En cas d'erreur lors de l'exécution de la requête SQL, une exception est attrapée
            // Un message d'erreur est enregistré dans les logs avec une indication du problème
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la recherche de l'utilisateur par email", ex);
        } finally {
            // Fermeture de toutes les ressources ouvertes, y compris la connexion à la base de données
            ConnexionDB.closeConnection();
        }

        // Retourne l'utilisateur trouvé ou null s'il n'existe pas
        return utilisateur;
    }

    @Override
    public Utilisateur existsByEmailAndPassword(String email, String motDePasse) {
        Utilisateur utilisateur = null; // Initialise l'utilisateur à null
        PreparedStatement ps = null; // Initialise la déclaration de requête à null

        try {
            ps = ConnexionDB.getConnection().prepareStatement(SQL_CONNEXION_PAR_EMAIL_AND_PASSWORD);
            ps.setString(1, email);
            ps.setString(2, motDePasse);

            ResultSet result = ps.executeQuery();

            if (result.next()) {
                // Création de l'objet Role à partir des données de la base de données
                Role role = new Role();
                role.setNom(result.getString("role_nom"));

                // Création de l'objet Utilisateur à partir des données de la base de données
                utilisateur = new Utilisateur();
                utilisateur.setId(result.getInt("id"));
                utilisateur.setNom(result.getString("nom"));
                utilisateur.setPrenom(result.getString("prenom"));
                utilisateur.setEmail(result.getString("email"));
                utilisateur.setMotDePasse(result.getString("mot_de_passe"));
                utilisateur.setRole(role);
            }
        } catch (SQLException ex) {
            // En cas d'erreur lors de l'exécution de la requête SQL, une exception est attrapée
            // Un message d'erreur est enregistré dans les logs avec une indication du problème
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la vérification de l'existence de l'utilisateur par email et mot de passe", ex);
        } finally {
            // Ferme la déclaration de requête pour libérer les ressources
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    // En cas d'erreur lors de la fermeture de la déclaration de requête, une exception est attrapée
                    // Un message d'erreur est enregistré dans les logs avec une indication du problème
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Erreur lors de la fermeture de la déclaration de requête", ex);
                }
            }
            // Ferme la connexion après l'exécution de la requête
            ConnexionDB.closeConnection();
        }

        return utilisateur; // Retourne l'utilisateur trouvé (ou null s'il n'existe pas)
    }

    @Override
    public List<Role> findAllRoles() {
        List<Role> listeRoles = null; // Initialise la liste des rôles à null
        PreparedStatement ps = null; // Initialise la déclaration de requête à null

        try {
            // Prépare la requête pour sélectionner tous les rôles de la base de données
            ps = ConnexionDB.getConnection().prepareStatement(SQL_SELECT_ROLES);

            // Exécute la requête et récupère les résultats dans le ResultSet
            ResultSet result = ps.executeQuery();

            listeRoles = new ArrayList<>(); // Initialise la liste des rôles

            // Parcours les résultats retournés par la requête
            while (result.next()) {
                // Pour chaque enregistrement, crée un nouvel objet Role
                Role role = new Role();

                // Affecte les valeurs des colonnes "id", "nom" et "description" de la table à l'objet Role
                role.setId(result.getInt("id"));
                role.setNom(result.getString("nom"));

                // Ajoute le rôle à la liste des rôles
                listeRoles.add(role);
            }
        } catch (SQLException ex) {
            // En cas d'erreur lors de l'exécution de la requête SQL, une exception est attrapée
            // Un message d'erreur est enregistré dans les logs avec une indication du problème
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la récupération de tous les rôles", ex);
        } finally {
            // Ferme la déclaration de requête pour libérer les ressources
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException ex) {
                    // En cas d'erreur lors de la fermeture de la déclaration de requête, une exception est attrapée
                    // Un message d'erreur est enregistré dans les logs avec une indication du problème
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Erreur lors de la fermeture de la déclaration de requête", ex);
                }
            }
            // Ferme la connexion après l'exécution de la requête
            ConnexionDB.closeConnection();
        }

        return listeRoles; // Retourne la liste des rôles récupérés (ou null s'il n'y en a aucun)
    }

    @Override
    public List<Utilisateur> findAllUsersByRole(String nomRole) {
        List<Utilisateur> listeUtilisateurs = new ArrayList<>();

        try {
            // Établissement d'une connexion à la base de données et préparation de la requête SQL pour récupérer tous les utilisateurs avec leur rôle
            try (Connection connection = ConnexionDB.getConnection(); PreparedStatement ps = connection.prepareStatement(SQL_SELECT_UTILISATEURS_PAR_ROLE); ResultSet result = ps.executeQuery()) {

                // Parcours des résultats obtenus de la requête SQL
                while (result.next()) {
                    // Création d'un nouvel objet Utilisateur pour chaque enregistrement dans la base de données
                    Utilisateur utilisateur = new Utilisateur();

                    // Récupération des attributs de l'utilisateur à partir du résultat de la requête
                    utilisateur.setId(result.getInt("utilisateur.id"));
                    utilisateur.setEmail(result.getString("utilisateur.email"));
                    utilisateur.setNom(result.getString("utilisateur.nom"));
                    utilisateur.setPrenom(result.getString("utilisateur.prenom"));
                    utilisateur.setMotDePasse(result.getString("utilisateur.mot_de_passe"));

                    // Création d'un objet Role pour l'utilisateur
                    Role role = new Role();
                    role.setId(result.getInt("role.id"));
                    role.setNom(result.getString("role.nom"));

                    // Attribution du rôle à l'utilisateur
                    utilisateur.setRole(role);

                    // Ajout de l'utilisateur à la liste
                    listeUtilisateurs.add(utilisateur);
                }
            }
        } catch (SQLException ex) {
            // En cas d'erreur lors de l'exécution de la requête SQL ou de la manipulation des résultats, une exception est attrapée
            // et un message d'erreur est enregistré dans les logs avec une indication du problème
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la récupération des utilisateurs", ex);
        } finally {
            // Fermeture de la connexion à la base de données dans tous les cas (même en cas d'exception)
            ConnexionDB.closeConnection();
        }

        // Retourne la liste des utilisateurs récupérés de la base de données
        return listeUtilisateurs;
    }

    @Override
    public Role findRoleByName(String nomRole) {
        Role role = null;
        try {
            PreparedStatement ps = ConnexionDB.getConnection().prepareStatement(SQL_SELECT_ROLE_ID_BY_NOM);
            ps.setString(1, nomRole);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // Crée un nouvel objet Role avec les données récupérées
                role = new Role();
                role.setId(rs.getInt("id"));
                role.setNom(rs.getString("nom"));
                // Si votre table de rôles a d'autres colonnes, vous pouvez les définir de la même manière
            }
        } catch (SQLException ex) {
            // Gestion des exceptions
        } finally {
            // Fermeture des ressources
        }
        return role;
    }

    public void ajouterDocument(Document document) {
        PreparedStatement ps = null; // Initialise la déclaration de requête à null

        try {
            // Prépare la requête d'insertion des données dans la table document
            ps = ConnexionDB.getConnection().prepareStatement(INSERT_DOCUMENT_QUERY);
            // Affecte les valeurs des attributs du document à la requête préparée
            ps.setString(1, document.getTitre());
            ps.setString(2, document.getDescription());
            ps.setString(3, document.getChemin());
            ps.setString(4, document.getType());
            ps.setInt(6, document.getExpediteur().getId());
            ps.setInt(7, document.getDestinataire().getId());

            // Exécute la requête d'insertion
            ps.executeUpdate();
        } catch (SQLException e) {
            // En cas d'erreur lors de l'exécution de la requête SQL, une exception est attrapée
            // Un message d'erreur est enregistré dans les logs avec une indication du problème
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de l'ajout du document", e);
        } finally {
            // Ferme la connexion après l'exécution de la requête
            ConnexionDB.closeConnection();
            // Ferme la déclaration de requête pour libérer les ressources
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    // En cas d'erreur lors de la fermeture de la déclaration de requête, une exception est attrapée
                    // Un message d'erreur est enregistré dans les logs avec une indication du problème
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Erreur lors de la fermeture de la déclaration de requête", e);
                }
            }
        }
    }

    @Override
    public boolean create(Utilisateur utilisateur, String nomRole) {
        Connection connexion = null;
        PreparedStatement psUtilisateur = null;
        PreparedStatement psRoleId = null;
        ResultSet rs = null;
        boolean utilisateurAjoute = false;

        try {
            connexion = ConnexionDB.getConnection();
            connexion.setAutoCommit(false);

            String sqlInsertUtilisateur = "INSERT INTO utilisateur (nom, prenom, email, mot_de_passe, role_id) VALUES (?, ?, ?, ?, (SELECT id FROM role WHERE nom = ?))";
            psUtilisateur = connexion.prepareStatement(sqlInsertUtilisateur);
            psUtilisateur.setString(1, utilisateur.getNom());
            psUtilisateur.setString(2, utilisateur.getPrenom());
            psUtilisateur.setString(3, utilisateur.getEmail());
            psUtilisateur.setString(4, utilisateur.getMotDePasse());
            psUtilisateur.setString(5, nomRole);

            int utilisateurInsertion = psUtilisateur.executeUpdate();

            // Vérifie si l'utilisateur a été ajouté avec succès
            if (utilisateurInsertion > 0) {
                // Valide la transaction
                connexion.commit();
                utilisateurAjoute = true;
            } else {
                // Annule la transaction
                connexion.rollback();
            }

        } catch (SQLException ex) {
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, null, ex);
            // En cas d'erreur lors de l'exécution de la transaction, annule la transaction
            if (connexion != null) {
                try {
                    connexion.rollback();
                } catch (SQLException exRollback) {
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, null, exRollback);
                }
            }
        } finally {
            // Ferme les ressources
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (psUtilisateur != null) {
                try {
                    psUtilisateur.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (psRoleId != null) {
                try {
                    psRoleId.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connexion != null) {
                try {
                    connexion.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }

        return utilisateurAjoute;
    }

    @Override
    public boolean update(Utilisateur utilisateur) {
        boolean retour = false; // Initialise le retour par défaut à false
        int nbLigne = 0; // Initialise le nombre de lignes affectées à zéro
        PreparedStatement ps = null; // Initialise la déclaration de requête à null

        try {
            // Prépare la requête pour mettre à jour l'utilisateur dans la table des utilisateurs
            ps = ConnexionDB.getConnection().prepareStatement(SQL_UPDATE_UTILISATEUR);

            // Affecte les valeurs des attributs de l'utilisateur à la requête préparée
            ps.setString(1, utilisateur.getEmail());
            ps.setString(2, utilisateur.getMotDePasse());
            ps.setInt(3, utilisateur.getId());

            // Exécute la requête de mise à jour dans la table des utilisateurs et récupère le nombre de lignes affectées
            nbLigne = ps.executeUpdate();
        } catch (SQLException e) {
            // En cas d'erreur lors de l'exécution de la requête SQL, une exception est attrapée
            // Un message d'erreur est enregistré dans les logs avec une indication du problème
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la mise à jour de l'utilisateur", e);
        } finally {
            // Ferme la déclaration de requête pour libérer les ressources
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    // En cas d'erreur lors de la fermeture de la déclaration de requête, une exception est attrapée
                    // Un message d'erreur est enregistré dans les logs avec une indication du problème
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Erreur lors de la fermeture de la déclaration de requête", e);
                }
            }
            // Ferme la connexion après l'exécution de la requête
            ConnexionDB.closeConnection();
        }

        // Vérifie si des lignes ont été affectées lors de la mise à jour
        if (nbLigne > 0) {
            retour = true; // Met à jour le retour à true si des lignes ont été mises à jour avec succès
        }

        return retour; // Retourne le résultat de l'opération de mise à jour (true si réussie, false sinon)
    }

    @Override
    public boolean delete(int id) {
        boolean retour = false; // Initialise le retour par défaut à false
        int nbLigne = 0; // Initialise le nombre de lignes affectées à zéro
        PreparedStatement ps = null;
        try {
            // Prépare la requête pour supprimer l'utilisateur par son ID
            ps = ConnexionDB.getConnection().prepareStatement(SQL_DELETE_UTILISATEUR_PAR_ID);
            // Affecte la valeur de l'ID à la requête préparée
            ps.setInt(1, id);
            // Supprime la ligne parente
            nbLigne = ps.executeUpdate();

            // Vérifie si des lignes ont été affectées lors de la suppression
            if (nbLigne > 0) {
                retour = true; // Met à jour le retour à true si des lignes ont été supprimées avec succès
            }
        } catch (SQLException ex) {
            // En cas d'erreur lors de l'exécution des requêtes SQL, une exception est attrapée
            // Un message d'erreur est enregistré dans les logs avec une indication du problème
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la suppression de l'utilisateur", ex);
        } finally {
            // Ferme la déclaration de requête pour libérer les ressources
            if (ps != null) {
                try {
                    ps.close();
                } catch (SQLException e) {
                    // En cas d'erreur lors de la fermeture de la déclaration de requête, une exception est attrapée
                    // Un message d'erreur est enregistré dans les logs avec une indication du problème
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Erreur lors de la fermeture de la déclaration de requête", e);
                }
            }
            // Ferme la connexion après l'exécution de la requête
            ConnexionDB.closeConnection();
        }

        return retour; // Retourne le résultat de l'opération de suppression (true si réussie, false sinon)
    }

    @Override
    public List<Document> findAllDocuments() {
        List<Document> documents = new ArrayList<>();

        try (Connection connection = ConnexionDB.getConnection(); PreparedStatement ps = connection.prepareStatement(SQL_SELECT_ALL_DOCUMENTS); ResultSet resultSet = ps.executeQuery()) {

            while (resultSet.next()) {
                Document document = new Document();
                document.setId(resultSet.getInt("id"));
                document.setTitre(resultSet.getString("titre"));
                document.setDescription(resultSet.getString("description"));
                document.setChemin(resultSet.getString("chemin"));
                document.setType(resultSet.getString("type"));
                document.setDateDenvoie(resultSet.getDate("date_envoi"));
                documents.add(document);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la récupération des documents", ex);
        }

        return documents;
    }

    @Override
    public void ajouterProjet(Projet projet) {
        Connection connexion = null;
        PreparedStatement psProjet = null;

        try {
            connexion = ConnexionDB.getConnection();
            connexion.setAutoCommit(false);

            psProjet = connexion.prepareStatement(SQL_INSERT_PROJET);
            psProjet.setString(1, projet.getDescription());
            psProjet.setString(2, projet.getChemin());
            psProjet.setInt(3, projet.getExpediteur_id());

            int projetInsertion = psProjet.executeUpdate();

            // Vérifie si le projet a été ajouté avec succès
            if (projetInsertion > 0) {
                // Valide la transaction
                connexion.commit();
            } else {
                // Annule la transaction
                connexion.rollback();
            }

        } catch (SQLException ex) {
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, null, ex);
            // En cas d'erreur lors de l'exécution de la transaction, annule la transaction
            if (connexion != null) {
                try {
                    connexion.rollback();
                } catch (SQLException exRollback) {
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, null, exRollback);
                }
            }
            // Gérer l'erreur localement (par exemple, journaliser, afficher un message d'erreur, etc.)
        } finally {
            // Ferme les ressources
            if (psProjet != null) {
                try {
                    psProjet.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (connexion != null) {
                try {
                    connexion.close();
                } catch (SQLException ex) {
                    Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
    
    @Override
    public List<Projet> findAllProjet() {
        List<Projet> listeProjets = new ArrayList<>();

        try (Connection connection = ConnexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(SQL_SELECT_PROJETS);
             ResultSet result = ps.executeQuery()) {

            while (result.next()) {
                Projet projet = new Projet();
                projet.setId(result.getInt("id"));
                projet.setDescription(result.getString("description"));
                projet.setChemin(result.getString("chemin"));
                projet.setExpediteur_id(result.getInt("expediteur_id"));
                listeProjets.add(projet);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ApplicationImplDao.class.getName()).log(Level.SEVERE, "Une erreur est survenue lors de la récupération des projets", ex);
        } finally {
            ConnexionDB.closeConnection();
        }

        return listeProjets;
    }
}



