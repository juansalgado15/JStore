package vista;

import dao.ProductoDAO;
import modelo.Producto;

public class TestInsertar {

    public static void main(String[] args) {

        Producto producto = new Producto();

        producto.setNombre("Laptop Gamer");

        producto.setDescripcion(
                "Laptop ASUS Ryzen 7"
        );

        producto.setPrecio(4500000);

        producto.setStock(8);

        ProductoDAO dao = new ProductoDAO();

        boolean resultado = dao.insertar(producto);

        if (resultado) {

            System.out.println(
                    "Producto insertado correctamente"
            );

        } else {

            System.out.println(
                    "Error al insertar producto"
            );
        }
    }
}
