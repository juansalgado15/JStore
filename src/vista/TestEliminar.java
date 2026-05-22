package vista;

import dao.ProductoDAO;

public class TestEliminar {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        boolean resultado =
                dao.eliminar(1);

        if (resultado) {

            System.out.println(
                    "Producto eliminado"
            );

        } else {

            System.out.println(
                    "Error al eliminar"
            );
        }
    }
}
