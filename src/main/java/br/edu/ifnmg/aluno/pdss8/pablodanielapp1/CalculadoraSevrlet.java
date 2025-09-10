/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package br.edu.ifnmg.aluno.pdss8.pablodanielapp1;

import br.edu.ifnmg.aluno.pdss8.pablodanielapp1.classes.Calculadora;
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
@WebServlet(name = "CalculadoraServlet", urlPatterns = {"/Calculadora"})
public class CalculadoraSevrlet 
        extends HttpServlet {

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
            Calculadora x = new Calculadora();
            String strA = request.getParameter("valorA");
            String strB = request.getParameter("valorB");
                        
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CalculadoraServlet</title>");
            out.println("<link rel=\"stylesheet\" href=\"css/style.css\"/>");
            out.println("</head>");
            out.println("<body>");
            try {
                x.setValorA(Double.parseDouble(strA));
                x.setValorB(Double.parseDouble(strB));

                out.println("<div class=\"container\">");
                out.println("<h1>Valor de " + strA +"+"+ strB + " resultado: " + x.somar() + "</h1>");
                out.println("<h1>Valor de " + strA +"-"+ strB + " resultado: " + x.subtrair() + "</h1>");
                out.println("<h1>Valor de " + strA +"*"+ strB + " resultado: " + x.multiplicar() + "</h1>");
                out.println("<h1>Valor de " + strA +"/"+ strB + " resultado: " + x.dividir() + "</h1>");
                out.println("</div>");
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
