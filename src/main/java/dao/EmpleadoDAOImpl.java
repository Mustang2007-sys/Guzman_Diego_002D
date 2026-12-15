package dao;

import conexion.ConexionBD;
import model.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmpleadoDAOImpl implements EmpleadoDAO {

    @Override
    public boolean guardar(Empleado empleado) {
        String sql = "INSERT INTO empleado (rut, nombre, telefono) VALUES (?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = ConexionBD.conectar();
            ps = conn.prepareStatement(sql);
            ps.setString(1, empleado.getRut());
            ps.setString(2, empleado.getNombre());
            ps.setInt(3, empleado.getTelefono());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar empleado: " + e.getMessage());
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar: " + e.getMessage());
            }
        }
    }

    @Override
    public Empleado buscarPorRut(String rut) {
        String sql = "SELECT * FROM empleado WHERE rut = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = ConexionBD.conectar();
            ps = conn.prepareStatement(sql);
            ps.setString(1, rut);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new Empleado(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getInt("telefono")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar empleado: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar: " + e.getMessage());
            }
        }
        return null;
    }

    @Override
    public ArrayList<Empleado> listarTodos() {
        ArrayList<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleado";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = ConexionBD.conectar();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Empleado(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getInt("telefono")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar empleados: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar: " + e.getMessage());
            }
        }
        return lista;
    }

    @Override
    public boolean actualizar(Empleado empleado) {
        String sql = "UPDATE empleado SET nombre = ?, telefono = ? WHERE rut = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = ConexionBD.conectar();
            ps = conn.prepareStatement(sql);
            ps.setString(1, empleado.getNombre());
            ps.setInt(2, empleado.getTelefono());
            ps.setString(3, empleado.getRut());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar empleado: " + e.getMessage());
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar: " + e.getMessage());
            }
        }
    }

    @Override
    public boolean eliminar(String rut) {
        String sql = "DELETE FROM empleado WHERE rut = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = ConexionBD.conectar();
            ps = conn.prepareStatement(sql);
            ps.setString(1, rut);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar empleado: " + e.getMessage());
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar: " + e.getMessage());
            }
        }
    }
}
