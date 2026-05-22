package dao;

import conexion.Conexion;
import modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    Conexion conexion = new Conexion();

    Connection con;

    PreparedStatement ps;

    // MÉTODO INSERTAR
    public boolean insertar(Producto producto) {

        String sql = "INSERT INTO productos "
                + "(nombre, descripcion, precio, stock) "
                + "VALUES (?, ?, ?, ?)";

        try {

            con = conexion.conectar();

            ps = con.prepareStatement(sql);

            ps.setString(1, producto.getNombre());

            ps.setString(2, producto.getDescripcion());

            ps.setDouble(3, producto.getPrecio());

            ps.setInt(4, producto.getStock());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(
                    "Error al insertar: "
                    + e.getMessage()
            );

            return false;
        }
    }

    // MÉTODO LISTAR
    public List<Producto> listar() {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos";

        try {

            con = conexion.conectar();

            ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Producto p = new Producto();

                p.setId(rs.getInt("id"));

                p.setNombre(rs.getString("nombre"));

                p.setDescripcion(
                        rs.getString("descripcion")
                );

                p.setPrecio(rs.getDouble("precio"));

                p.setStock(rs.getInt("stock"));

                lista.add(p);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al listar: "
                    + e.getMessage()
            );
        }

        return lista;
    }

    // MÉTODO ACTUALIZAR
    public boolean actualizar(Producto producto) {

        String sql = "UPDATE productos "
                + "SET nombre=?, descripcion=?, "
                + "precio=?, stock=? "
                + "WHERE id=?";

        try {

            con = conexion.conectar();

            ps = con.prepareStatement(sql);

            ps.setString(1, producto.getNombre());

            ps.setString(2, producto.getDescripcion());

            ps.setDouble(3, producto.getPrecio());

            ps.setInt(4, producto.getStock());

            ps.setInt(5, producto.getId());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(
                    "Error al actualizar: "
                    + e.getMessage()
            );

            return false;
        }
    }

    // MÉTODO ELIMINAR
    public boolean eliminar(int id) {

        String sql =
                "DELETE FROM productos WHERE id=?";

        try {

            con = conexion.conectar();

            ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(
                    "Error al eliminar: "
                    + e.getMessage()
            );

            return false;
        }
    }
}