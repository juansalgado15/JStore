package vista;

import dao.ProductoDAO;
import modelo.Producto;

import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        ProductoDAO dao = new ProductoDAO();

        int opcion;

        do {

            System.out.println("\n===== JSTORE CRUD =====");

            System.out.println("1. Insertar producto");

            System.out.println("2. Listar productos");

            System.out.println("3. Actualizar producto");

            System.out.println("4. Eliminar producto");

            System.out.println("5. Salir");

            System.out.print("Seleccione una opción: ");

            opcion = teclado.nextInt();

            teclado.nextLine();

            switch (opcion) {

                case 1:

                    Producto nuevo = new Producto();

                    System.out.print("Nombre: ");
                    nuevo.setNombre(
                            teclado.nextLine()
                    );

                    System.out.print("Descripción: ");
                    nuevo.setDescripcion(
                            teclado.nextLine()
                    );

                    System.out.print("Precio: ");
                    nuevo.setPrecio(
                            teclado.nextDouble()
                    );

                    System.out.print("Stock: ");
                    nuevo.setStock(
                            teclado.nextInt()
                    );

                    if (dao.insertar(nuevo)) {

                        System.out.println(
                                "Producto insertado"
                        );

                    } else {

                        System.out.println(
                                "Error al insertar"
                        );
                    }

                    break;

                case 2:

                    List<Producto> lista =
                            dao.listar();

                    for (Producto p : lista) {

                        System.out.println(
                                "\nID: "
                                + p.getId()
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
                                "-------------------"
                        );
                    }

                    break;

                case 3:

                    Producto actualizar =
                            new Producto();

                    System.out.print(
                            "ID del producto: "
                    );

                    actualizar.setId(
                            teclado.nextInt()
                    );

                    teclado.nextLine();

                    System.out.print(
                            "Nuevo nombre: "
                    );

                    actualizar.setNombre(
                            teclado.nextLine()
                    );

                    System.out.print(
                            "Nueva descripción: "
                    );

                    actualizar.setDescripcion(
                            teclado.nextLine()
                    );

                    System.out.print(
                            "Nuevo precio: "
                    );

                    actualizar.setPrecio(
                            teclado.nextDouble()
                    );

                    System.out.print(
                            "Nuevo stock: "
                    );

                    actualizar.setStock(
                            teclado.nextInt()
                    );

                    if (dao.actualizar(
                            actualizar)) {

                        System.out.println(
                                "Producto actualizado"
                        );

                    } else {

                        System.out.println(
                                "Error al actualizar"
                        );
                    }

                    break;

                case 4:

                    System.out.print(
                            "ID del producto a eliminar: "
                    );

                    int idEliminar =
                            teclado.nextInt();

                    if (dao.eliminar(
                            idEliminar)) {

                        System.out.println(
                                "Producto eliminado"
                        );

                    } else {

                        System.out.println(
                                "Error al eliminar"
                        );
                    }

                    break;

                case 5:

                    System.out.println(
                            "Saliendo del sistema..."
                    );

                    break;

                default:

                    System.out.println(
                            "Opción inválida"
                    );
            }

        } while (opcion != 5);

        teclado.close();
    }
}