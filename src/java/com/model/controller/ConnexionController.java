package com.model.controller;

import com.model.dao.ApplicationImplDao;
import com.model.entities.Utilisateur;
import com.model.service.ApplicationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class ConnexionController extends HttpServlet {

    private ApplicationService applicationService;
    private Utilisateur utilisateur;
    private String message;

    @Override
    public void init() throws ServletException {
        super.init();
        this.applicationService = new ApplicationService(new ApplicationImplDao());
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String sauvegarde = request.getParameter("sauvegarde");

        // Vérifier l'email et le mot de passe dans la base de données
        utilisateur = applicationService.verifierEmailMotDePasse(email, password);

        if (utilisateur != null) {
            HttpSession session = request.getSession(true);
            session.setAttribute("utilisateur", utilisateur); // Stocker l'objet Utilisateur dans la session
            message=utilisateur.getPrenom()+ " " + utilisateur.getNom() ;
            session.setAttribute("message" , message);

            if (sauvegarde != null && sauvegarde.equals("yes")) {
                // Si l'utilisateur a choisi de sauvegarder ses informations de connexion
                Cookie nomCookie = new Cookie("email", email);
                Cookie prenomCookie = new Cookie("password", password);
                // Définir la durée de validité des cookies
                nomCookie.setMaxAge(60 * 60);
                prenomCookie.setMaxAge(60 * 60);
                // Ajouter les cookies à la réponse
                response.addCookie(nomCookie);
                response.addCookie(prenomCookie);
            }

            // Vérifier si l'utilisateur est un administrateur
            if (utilisateur.getRole().getNom().equals("Administrateur")) {
            // Rediriger vers la page d'administration.jsp
            response.sendRedirect("administration.jsp");
        } else {
            // Redirection vers la page d'accueil
            response.sendRedirect("index.jsp");
        }
    } else {
        // Si l'authentification a échoué, renvoyer l'utilisateur à la page de connexion avec un message d'erreur
        String message = "L'email ou le mot de passe est invalide";
        request.setAttribute("message", message);
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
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
        return "Short description";
    }
}
