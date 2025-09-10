package br.edu.ifnmg.aluno.pdss8.pablodanielapp1;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import br.edu.ifnmg.aluno.pdss8.pablodanielapp1.classes.Ponto;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author PABLO DANIEL
 */
@WebServlet(urlPatterns = {"/Pontos"})
public class PontosServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            String px1 = request.getParameter("pontoxA");
            String py1 = request.getParameter("pontoyA");
            String px2 = request.getParameter("pontoxB");
            String py2 = request.getParameter("pontoyB");
            

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Pontos</title>");
            out.println("</head>");
            out.println("<body>");
            try {
                Ponto p1 = new Ponto(Double.parseDouble(px1),Double.parseDouble(py1));
                Ponto p2 = new Ponto(Double.parseDouble(px2),Double.parseDouble(py2));
                
                out.println("<div class=\"container\"><h1>A distância entre o "+p1.toString() +
                        "e o"+p2.toString()+"é : " + p1.calcularDistancia(p2.getX(), p2.getY())+ "</h1></div>");
                
            } catch (NumberFormatException e) {
                out.println("<div class=\"container erro\"><h1>Erro: você precisa digitar números válidos!</h1></div>");
            }
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
