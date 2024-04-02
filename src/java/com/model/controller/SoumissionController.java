package com.model.controller;

import com.model.dao.ApplicationImplDao;
import com.model.entities.Projet;
import com.model.entities.Utilisateur;
import com.model.service.ApplicationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Paths;
import java.util.List;

@MultipartConfig
public class SoumissionController extends HttpServlet {

    private ApplicationService applicationService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.applicationService = new ApplicationService(new ApplicationImplDao());
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        // Récupérer les données du formulaire
        String description = request.getParameter("description");
        Part fichierPart = request.getPart("fichier");
        String nomFichier = getSubmittedFileName(fichierPart); // Nom d'origine du fichier

        // Récupérer l'utilisateur de la session
        Utilisateur utilisateur = (Utilisateur) request.getSession().getAttribute("utilisateur");

        if (utilisateur != null) {
            // Obtenez le chemin absolu du dossier de votre projet sur le serveur
            String cheminProjet = request.getServletContext().getRealPath("/"); // Chemin absolu du projet

            // Créer un objet Projet avec l'identifiant de l'utilisateur
            Projet projet = new Projet(description, nomFichier, utilisateur.getId());

            // Écrivez le contenu du fichier soumis dans le dossier du projet
            File fichierDestination = new File(cheminProjet, nomFichier);
            try (InputStream fichierContenu = fichierPart.getInputStream(); OutputStream outputStream = new FileOutputStream(fichierDestination)) {
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = fichierContenu.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
            } catch (IOException ex) {
                // Gérer les erreurs d'écriture de fichier
                ex.printStackTrace();
                response.sendRedirect("erreur.jsp");
                return;
            }

            // Appeler la méthode du service pour ajouter le projet dans la base de données
            applicationService.ajouterProjet(projet);
            // Rediriger vers une page de confirmation
            response.sendRedirect("index.jsp");
        } else {
            // Rediriger vers une page de connexion si l'utilisateur n'est pas connecté
            response.sendRedirect("login.jsp");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Projet> projets = applicationService.afficherLesProjets();

        request.setAttribute("projets", projets);
        request.getRequestDispatcher("publication.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "SoumissionController";
    }

    private String getSubmittedFileName(Part part) {
        for (String content : part.getHeader("content-disposition").split(";")) {
            if (content.trim().startsWith("filename")) {
                String originalFileName = content.substring(content.indexOf('=') + 1).trim().replace("\"", "");
                // Récupérer uniquement le nom du fichier sans le chemin complet
                return Paths.get(originalFileName).getFileName().toString();
            }
        }
        return null;
    }
}
