package com.model.controller;

import com.model.dao.ApplicationImplDao;
import com.model.entities.Utilisateur;
import com.model.service.ApplicationService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class AdministrationController extends HttpServlet {
    
    private ApplicationService applicationService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.applicationService = new ApplicationService(new ApplicationImplDao());
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            String action = request.getParameter("action");
            if (action != null) {
                switch (action) {
                    case "delete":
                        deleteUtilisateur(request, response);
                        break;
                    case "update":
                        updateUtilisateur(request, response);
                        break;
                    default:
                        out.println("<h1>Action non prise en charge.</h1>");
                        break;
                }
            } else {
                out.println("<h1>Action manquante dans la requête.</h1>");
            }
        }
    }
    
    private void deleteUtilisateur(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.isEmpty()) {
            try {
                int id = Integer.parseInt(idStr);
                boolean deleteSuccess = applicationService.supprimerUnUtilisateur(id);
                if (deleteSuccess) {
                    response.sendRedirect("administration.jsp");
                } else {
                    response.getWriter().println("<h1>Erreur lors de la suppression de l'utilisateur.</h1>");
                }
            } catch (NumberFormatException e) {
                response.getWriter().println("<h1>Erreur lors de la conversion de l'ID en entier.</h1>");
            }
        } else {
            response.getWriter().println("<h1>Paramètre d'ID manquant dans la requête.</h1>");
        }
    }
    
    private void updateUtilisateur(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
       response.setContentType("text/html;charset=UTF-8");
    try (PrintWriter out = response.getWriter()) {
        // Récupérer l'ID de l'utilisateur à modifier à partir des paramètres de la requête
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.isEmpty()) {
            try {
                int id = Integer.parseInt(idStr);

                // Récupérer les nouveaux paramètres de l'utilisateur à partir du formulaire
                String newEmail = request.getParameter("email");
                String newPassword = request.getParameter("password");

                // Créer un objet Utilisateur avec les nouvelles valeurs
                Utilisateur utilisateur = new Utilisateur();
                utilisateur.setId(id);
                utilisateur.setEmail(newEmail);
                utilisateur.setMotDePasse(newPassword);

                // Mettre à jour l'utilisateur en utilisant le service
                boolean updateSuccess = applicationService.UpdateUnUtilisateur(utilisateur);

                if (updateSuccess) {
                    // Si la mise à jour réussit, rediriger vers la page d'administration
                    response.sendRedirect("administration.jsp");
                } else {
                    out.println("<h1>Erreur lors de la modification de l'utilisateur.</h1>");
                }
            } catch (NumberFormatException e) {
                out.println("<h1>Erreur lors de la conversion de l'ID en entier.</h1>");
            }
        } else {
            out.println("<h1>Paramètre d'ID manquant dans la requête.</h1>");
        }
    }
    
   
}

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    // Récupérer la liste des utilisateurs depuis le service ou DAO
    
}

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
        
    }

    @Override
    public String getServletInfo() {
        return "administrationController";
    }
}
