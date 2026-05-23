<%@page import="modelo.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%

    Producto p = (Producto) request.getAttribute("producto");

%>

<!DOCTYPE html>
<html>
    <link rel="stylesheet" href="css/estilos.css">
<head>
    <meta charset="UTF-8">
    <title>Editar Producto</title>
</head>
<body>

    <h1>Editar Producto</h1>

    <form action="ProductoServlet" method="POST">

        <input type="hidden" name="accion" value="actualizar">

        ID:
        <input type="text" name="txtId"
               value="<%= p.getId()%>" readonly>

        <br><br>

        Nombre:
        <input type="text" name="txtNombre"
               value="<%= p.getNombre()%>">

        <br><br>

        Precio:
        <input type="number" step="0.01"
               name="txtPrecio"
               value="<%= p.getPrecio()%>">

        <br><br>

        Stock:
        <input type="number"
               name="txtStock"
               value="<%= p.getStock()%>">

        <br><br>

        <input type="submit" value="Actualizar">

    </form>

</body>
</html>
