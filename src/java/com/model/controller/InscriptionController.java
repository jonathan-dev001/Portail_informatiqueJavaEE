package com.model.controller;

import com.model.dao.ApplicationImplDao;
import com.model.entities.Utilisateur;
import com.model.service.ApplicationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class InscriptionController extends HttpServlet {

    private ApplicationService applicationService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.applicationService = new ApplicationService(new ApplicationImplDao());
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        // Créer un objet Utilisateur
        Utilisateur utilisateur = new Utilisateur(nom, prenom, email, password, role);

        // Appeler la méthode du service avec l'utilisateur et le rôle
        boolean ajoutReussi = applicationService.ajouterUnUtilisateurAvecUnRole(utilisateur, role);

        if (ajoutReussi) {
            String message = "L'utilisateur " + nom + " " + prenom + " a été inscrit avec succès";
            request.setAttribute("message", message);
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            String message = "Échec de l'inscription de l'utilisateur " + nom + " " + prenom;
            request.setAttribute("message", message);        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "inscriptionController";
    }
}
