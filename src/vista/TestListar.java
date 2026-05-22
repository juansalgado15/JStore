package vista;

import dao.ProductoDAO;
import modelo.Producto;

import java.util.List;

public class TestListar {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        List<Producto> lista = dao.listar();

        for (Producto p : lista) {

            System.out.println(
                    "ID: " + p.getId()
            );

            System.out.println(
                    "Nombre: "
                    + p.getNombre()
            );

            System.out.println(
                    "Descripción: "
                    + p.getDescripcion()
            );

            System.out.println(
                    "Precio: "
                    + p.getPrecio()
            );

            System.out.println(
                    "Stock: "
                    + p.getStock()
            );

            System.out.println(
                    "----------------------"
            );
        }
    }
}