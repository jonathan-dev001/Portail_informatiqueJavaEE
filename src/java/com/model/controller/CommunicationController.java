package com.model.controller;

import com.model.entities.Document;
import com.model.entities.Utilisateur;
import com.model.service.ApplicationService;
import com.model.dao.ApplicationImplDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@WebServlet("/GestionDocumentController")
@MultipartConfig
public class CommunicationController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String destinataireId = request.getParameter("destinataireId");
        Part fichierPart = request.getPart("fichier");
        String nomFichier = Paths.get(fichierPart.getSubmittedFileName()).getFileName().toString();
        InputStream contenuFichier = fichierPart.getInputStream();

        // Chemin où le fichier sera stocké sur le serveur
        String cheminFichier = "D:\\ROSEMONT3EMESESSION\\AppWeb\\TestPortailInformatique\\web\\WEB-INF" + nomFichier;
        Files.copy(contenuFichier, Paths.get(cheminFichier), StandardCopyOption.REPLACE_EXISTING);

        ApplicationService service = new ApplicationService(new ApplicationImplDao());
        int id = Integer.parseInt(destinataireId);
        Utilisateur destinataire = service.chercherUtilisateurParID(id);

        // Création d'un document avec des valeurs par défaut pour le titre et la description
        Document document = new Document();
        document.setTitre("Titre par défaut");
        document.setDescription("Description par défaut");
        document.setChemin(cheminFichier);
        document.setExpediteur((Utilisateur) request.getSession().getAttribute("utilisateur"));
        document.setDestinataire(destinataire);

        // Ajout du document
        service.ajouterDocument(document);

        // Redirection vers la page de profil
        response.sendRedirect("profile.jsp");
    }
}

