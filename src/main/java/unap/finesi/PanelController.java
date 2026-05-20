
package unap.finesi;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


//@WebServlet(name = "PanelController", urlPatterns = {"/panel"})
//
@WebServlet(urlPatterns = {"/panel"})

public class PanelController extends HttpServlet 
{

    private void doSomething()
    {
        
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        //response.setContentType("text/html;charset=UTF-8");
        //PrintWriter out = response.getWriter();  
        //out.println("Hi");
        
        
        // Matriz con 3 campos (ID, Nombre, Rol) y 2 filas
        String[][] datos = {
            {"1", "Juan Pérez", "Administrador"},
            {"2", "Ana García", "Editor"},
            {"3", "Mario García", "Editor"},
        };

        request.setAttribute("listaUsuarios", datos);
        request.getRequestDispatcher("/vistaPanelOk.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        
    }

}
