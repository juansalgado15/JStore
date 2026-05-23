package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    Connection con;

    public Connection conectar() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/jstoreweb",
                    "root",
                    "Lostorosnegros1515+"
            );

            System.out.println("Conexion exitosa");

        } catch (Exception e) {

            System.out.println("Error de conexion: " + e);

        }

        return con;
    }
}
