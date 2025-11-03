package controller;

import jakarta.servlet.ServletException;
//import service.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import service.SpecialiteService;
import dao.Specialite;
import dao.SpecialiteDao;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.x.protobuf.MysqlxCrud.Update;

import service.SpecialiteService;
@WebServlet(name="cs",urlPatterns = "*.do")
public class SpecialiteServlet extends HttpServlet {
	private SpecialiteService metier;
	public void init() throws ServletException {
        super.init();
        // INITIALISATION du champ d'instance — pas une variable locale
        this.metier = new SpecialiteService();
    }

	protected void doGet(HttpServletRequest request, 
			HttpServletResponse response) throws ServletException, IOException {
		
		String path=request.getServletPath();
		if(path.equals("/index.do")) {
			List<Specialite> specialites =metier.listAll();
			request.setAttribute("specialites", specialites);
			request.getRequestDispatcher("specialites.jsp").forward(request, response);
		}
		else if (path.equals("/Ajoute.do")) {
			request.setAttribute("specialite", new Specialite());
			request.getRequestDispatcher("ajoute.jsp").forward(request, response);
		}
		else if (path.equals("/SaveSpecialite.do")) {
			String nom=request.getParameter("nom");
			String description=request.getParameter("description");
			Specialite  s =new Specialite(nom, description);
			metier.add(s);
			request.setAttribute("specialite",s);
			//response.sendRedirect("index.do");
			request.getRequestDispatcher("ajoute.jsp").forward(request, response);
		}
		else if (path.equals("/modifier.do")) {
			int id =Integer.parseInt(request.getParameter("id"));
			Specialite s =metier.getById(id);
			request.setAttribute("specialite",s);
			request.getRequestDispatcher("modifier.jsp").forward(request, response);
		}
		else if (path.equals("/SauvegarderModification.do")) {
			int id =Integer.parseInt(request.getParameter("id"));
			String nom=request.getParameter("nom");
			String description=request.getParameter("description");
			Specialite s = new Specialite();
			s.setId(id);s.setNom(nom);s.setDescription(description);
			metier.update(s);
			response.sendRedirect("index.do");

		}
		else if (path.equals("/supprimer.do")) {
			int id =Integer.parseInt(request.getParameter("id"));
			metier.delete(id);
			response.sendRedirect("index.do");
			
		}
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
