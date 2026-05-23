<%@page import="java.util.List"%>
<%@page import="modelo.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <link rel="stylesheet" href="css/estilos.css">
<head>
    <meta charset="UTF-8">
    <title>Lista Productos</title>
</head>
<body>

    <h1>Lista de Productos</h1>

    <form action="ProductoServlet" method="POST">

        <input type="hidden" name="accion" value="agregar">

        Nombre:
        <input type="text" name="txtNombre" required>

        Precio:
        <input type="number" step="0.01" name="txtPrecio" required>

        Stock:
        <input type="number" name="txtStock" required>

        <input type="submit" value="Agregar">

    </form>

    <br><br>

    <table border="1">

        <thead>
            <tr>
                <th>ID</th>
                <th>NOMBRE</th>
                <th>PRECIO</th>
                <th>STOCK</th>
                <th>ACCIONES</th>
            </tr>
        </thead>

        <tbody>

            <%

                List<Producto> lista =
                        (List<Producto>) request.getAttribute("productos");

                if(lista != null){

                    for(Producto p : lista){

            %>

            <tr>

                <td><%= p.getId()%></td>
                <td><%= p.getNombre()%></td>
                <td><%= p.getPrecio()%></td>
                <td><%= p.getStock()%></td>

                <td>

                    <a href="ProductoServlet?accion=editar&id=<%= p.getId()%>">
                        Editar
                    </a>

                    |

                    <a href="ProductoServlet?accion=eliminar&id=<%= p.getId()%>"
onclick="return confirm('¿Desea eliminar este producto?')">
                        Eliminar
                    </a>

                </td>

            </tr>

            <%

                    }
                }

            %>

        </tbody>

    </table>

</body>
</html>
