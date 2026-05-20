package unap.finesi;

import unap.models.DAO;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(urlPatterns = {"/home"})

public class HomeController extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        response.setContentType("text/html;charset=UTF-8");
        
        PrintWriter out = response.getWriter();
        //out.println("Hola Home aqui conectaremos a l BD");
        
        
        // 1. Instanciar + conexión UNA SOLA VEZ
        DAO dao = new DAO( "dbtest" );


        // 2. Llamar a getTable solo con el nombre de la tabla
        String listaUsuarios = dao.getTable("finesi");

        //out.println( dao.sanitizeName("test") );
        out.println( dao.sanitizeName("dicTest") );
        out.println( dao.sanitizeName("security.test") );
        
        
        String query = dao.Select("public.finesi")
                  .Where("Id", 1)
                  .And("rol", ">", 0)
                  //.Not("nombre", "LIKE", "Prueba")
                  .Or("becado", "=", true)
                  .OrderByDesc("Id")
                  .Fetch();
        
        out.println( query );
        
        
        out.print("<pre>" + listaUsuarios + "</pre>");
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        response.setContentType("text/html;charset=UTF-8");
        
        PrintWriter out = response.getWriter();
        out.println("Hola POST");        
    }

}