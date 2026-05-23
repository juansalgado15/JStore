package servlet;

import dao.ProductoDAO;
import modelo.Producto;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ProductoServlet", urlPatterns = {"/ProductoServlet"})
public class ProductoServlet extends HttpServlet {

    Producto p = new Producto();
    ProductoDAO dao = new ProductoDAO();

    int id;
    double precio;
    int stock;
    String nombre;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion.equalsIgnoreCase("listar")) {

            request.setAttribute("productos", dao.listar());
            request.getRequestDispatcher("listar.jsp").forward(request, response);

        } else if (accion.equalsIgnoreCase("agregar")) {

            nombre = request.getParameter("txtNombre");
            precio = Double.parseDouble(request.getParameter("txtPrecio"));
            stock = Integer.parseInt(request.getParameter("txtStock"));

            p.setNombre(nombre);
            p.setPrecio(precio);
            p.setStock(stock);

            dao.agregar(p);

            response.sendRedirect("ProductoServlet?accion=listar");

        } else if (accion.equalsIgnoreCase("editar")) {

            id = Integer.parseInt(request.getParameter("id"));

            Producto producto = dao.listarId(id);

            request.setAttribute("producto", producto);

            request.getRequestDispatcher("editar.jsp").forward(request, response);

        } else if (accion.equalsIgnoreCase("actualizar")) {

            id = Integer.parseInt(request.getParameter("txtId"));
            nombre = request.getParameter("txtNombre");
            precio = Double.parseDouble(request.getParameter("txtPrecio"));
            stock = Integer.parseInt(request.getParameter("txtStock"));

            p.setId(id);
            p.setNombre(nombre);
            p.setPrecio(precio);
            p.setStock(stock);

            dao.actualizar(p);

            response.sendRedirect("ProductoServlet?accion=listar");

        } else if (accion.equalsIgnoreCase("eliminar")) {

            id = Integer.parseInt(request.getParameter("id"));

            dao.eliminar(id);

            response.sendRedirect("ProductoServlet?accion=listar");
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
