package vista;

import conexion.Conexion;
import java.sql.Connection;

public class TestConexion {

    public static void main(String[] args) {

        Conexion conexion = new Conexion();

        Connection con = conexion.conectar();

        if (con != null) {

            System.out.println("La conexión fue exitosa");

        } else {

            System.out.println("La conexión falló");
        }
    }
}