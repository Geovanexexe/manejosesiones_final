/*
 * Estudiante: Geovany
 * Descripción: Servlet que lista los productos desde la base de datos
 *              y construye una tabla HTML para mostrarlos al usuario.
 *              Además, permite agregar productos al carrito de compras.
 */

package org.geovany.webapp.manejosesion.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.geovany.webapp.manejosesion.models.Producto;
import org.geovany.webapp.manejosesion.services.*;
import org.geovany.webapp.manejosesion.services.LoginService;
import org.geovany.webapp.manejosesion.services.LoginServiceSessionImplement;
import org.geovany.webapp.manejosesion.services.ProductoService;
import org.geovany.webapp.manejosesion.services.ProductoServiceJdbcImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;
@WebServlet({"/productos.html", "/productos"})
public class ProductoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Obtenemos la conexión desde el filtro y la usamos para hablar con la base de datos
        Connection conn = (Connection) req.getAttribute("conn");
        //Instanciamos el objeto Producto ServiceJdbcImplement
        //ProductoService service = new ProductoServiceImplement();
        ProductoService service = new ProductoServiceJdbcImpl(conn);
        List<Producto> productos = service.listar();

        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> usernameOptional = auth.getUsername(req);

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("    <head>");
            out.println("        <meta charset=\"UTF-8\">");
            out.println("        <title>Listado de Productos</title>");
            out.println("        <link rel=\"stylesheet\" href=\"" + req.getContextPath() + "/css/styles.css\">");
            out.println("    </head>");
            out.println("    <body>");
            out.println("        <div class='header'><h1>Sistema de Compras - Geovany</h1></div>");
            out.println("        <div class='container'>");
            out.println("        <h1>Listado de Productos!</h1>");
            if (usernameOptional.isPresent()) {
                out.println("<div style='color: blue;'>Hola " + usernameOptional.get() + " Bienvenido!</div>");
            }
            out.println("<table>");
            out.println("<tr>");
            out.println("<th>id</th>");
            out.println("<th>nombre</th>");
            out.println("<th>stock</th>");
            out.println("<th>fecha produccion </th>");
            if (usernameOptional.isPresent()) {
                out.println("<th>precio</th>");
                out.println("<th>Opciones</th>");
            }
            out.println("</tr>");
            productos.forEach(p -> {
                out.println("<tr>");
                out.println("<td>" + p.getId() + "</td>");
                out.println("<td>" + p.getNombreProducto() + "</td>");
                out.println("<td>" + p.getStock() + "</td>");
                out.println("<td>" + p.getFechaElaboracion() + "</td>");
                if (usernameOptional.isPresent()) {
                    out.println("<td>" + p.getPrecio() + "</td>");
                    out.println("<td><a href=\""
                            +req.getContextPath()
                            +"/agregar-carro?id="
                            +p.getId()
                            + "\">Agregar Producto al carro</a></td>");
                }
                out.println("</tr>");
            });
            out.println("</table>");
                        out.println("        </div>");
            out.println("    </body>");
            out.println("</html>");
        }
    }
}
