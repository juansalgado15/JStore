package vista;

import dao.ProductoDAO;
import modelo.Producto;

public class TestActualizar {

    public static void main(String[] args) {

        Producto producto = new Producto();

        producto.setId(1);

        producto.setNombre(
                "Laptop Gamer ASUS TUF"
        );

        producto.setDescripcion(
                "Ryzen 7 RTX 4060"
        );

        producto.setPrecio(5200000);

        producto.setStock(5);

        ProductoDAO dao = new ProductoDAO();

        boolean resultado =
                dao.actualizar(producto);

        if (resultado) {

            System.out.println(
                    "Producto actualizado"
            );

        } else {

            System.out.println(
                    "Error al actualizar"
            );
        }
    }
}
