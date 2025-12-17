package Controleur;

import Model.Etudiant;
import Model.ListeEtudiant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/ControlServlet")
public class ControlServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        List<Etudiant> etudiantList = new ArrayList<>();
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String Filliere = req.getParameter("filliere");
        try{
            ListeEtudiant listeEtudiant = new ListeEtudiant();
            etudiantList = listeEtudiant.GetByFilliere(Filliere);
            for(Etudiant e : etudiantList) {
                System.out.println(e);
                req.setAttribute("filliere",etudiantList);
                req.getRequestDispatcher("/afficher.jsp?fi="+Filliere).forward(req,res);
            }
        }
        finally {
            out.close();
        }
    }
}
