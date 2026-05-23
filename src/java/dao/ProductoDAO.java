package dao;

import conexion.Conexion;
import modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    Conexion cn = new Conexion();
    Connection con;

    PreparedStatement ps;
    ResultSet rs;

    // LISTAR
    public List listar() {

        ArrayList<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos";

        try {

            con = cn.conectar();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {

                Producto p = new Producto();

                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));

                lista.add(p);
            }

        } catch (Exception e) {

            System.out.println("Error listar: " + e);

        }

        return lista;
    }

    // AGREGAR
    public boolean agregar(Producto p) {

        String sql = "INSERT INTO productos(nombre, precio, stock) VALUES(?,?,?)";

        try {

            con = cn.conectar();
            ps = con.prepareStatement(sql);

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println("Error agregar: " + e);

            return false;
        }
    }

    // OBTENER PRODUCTO
    public Producto listarId(int id) {

        Producto p = new Producto();

        String sql = "SELECT * FROM productos WHERE id=" + id;

        try {

            con = cn.conectar();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {

                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
            }

        } catch (Exception e) {

            System.out.println("Error listarId: " + e);

        }

        return p;
    }

    // ACTUALIZAR
    public boolean actualizar(Producto p) {

        String sql = "UPDATE productos SET nombre=?, precio=?, stock=? WHERE id=?";

        try {

            con = cn.conectar();

            ps = con.prepareStatement(sql);

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getId());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println("Error actualizar: " + e);

            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int id) {

        String sql = "DELETE FROM productos WHERE id=" + id;

        try {

            con = cn.conectar();
            ps = con.prepareStatement(sql);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println("Error eliminar: " + e);

            return false;
        }
    }
}