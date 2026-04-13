/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.model.bl.StatefulSBLocal;

/**
 *
 * @author johan
 */
public class AddNumberServlet extends HttpServlet {

  @EJB StatefulSBLocal sis;
   

    
  
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String numStr=request.getParameter("num");
        Integer num =Integer.parseInt(numStr);
        sis.add(num);
       request.setAttribute("numStr", numStr);
       request.getRequestDispatcher("add_outcome.jsp").forward(request, response);
    }

 
}
