package dao;

import conexion.ConexionBD;
import model.Descubrimiento;
import model.Empleado;
import model.Estrella;
import model.Galaxia;
import model.Planeta;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DescubrimientoDAOImpl implements DescubrimientoDAO {

    @Override
    public boolean guardar(Descubrimiento d) {
        String sqlPadre = "INSERT INTO descubrimiento (codigo, nombre, fecha_creacion, estado, empleado_rut) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = ConexionBD.conectar();
            conn.setAutoCommit(false);

            try (PreparedStatement psPadre = conn.prepareStatement(sqlPadre)) {
                psPadre.setString(1, d.getCodigo());
                psPadre.setString(2, d.getNombre());
                psPadre.setDate(3, Date.valueOf(d.getFechaCreacion()));
                psPadre.setString(4, d.getEstado());
                psPadre.setString(5, d.getEmpleado().getRut());
                psPadre.executeUpdate();
            }

            if (d instanceof Estrella) {
                Estrella e = (Estrella) d;
                String sqlHija = "INSERT INTO estrella (codigo, tipo_estrella, temperatura_kelvin, distancia_km) VALUES (?, ?, ?, ?)";
                try (PreparedStatement psHija = conn.prepareStatement(sqlHija)) {
                    psHija.setString(1, e.getCodigo());
                    psHija.setString(2, e.getTipoEstrella());
                    psHija.setDouble(3, e.getTemperaturaKelvin());
                    psHija.setDouble(4, e.getDistanciaKm());
                    psHija.executeUpdate();
                }
            } else if (d instanceof Planeta) {
                Planeta p = (Planeta) d;
                String sqlHija = "INSERT INTO planeta (codigo, tipo_planeta, masa_terrestre, distancia_ua) VALUES (?, ?, ?, ?)";
                try (PreparedStatement psHija = conn.prepareStatement(sqlHija)) {
                    psHija.setString(1, p.getCodigo());
                    psHija.setString(2, p.getTipoPlaneta());
                    psHija.setDouble(3, p.getMasaTerrestre());
                    psHija.setDouble(4, p.getDistanciaUa());
                    psHija.executeUpdate();
                }
            } else if (d instanceof Galaxia) {
                Galaxia g = (Galaxia) d;
                String sqlHija = "INSERT INTO galaxia (codigo, tipo_galaxia, distancia_mpc, cantidad_estrellas) VALUES (?, ?, ?, ?)";
                try (PreparedStatement psHija = conn.prepareStatement(sqlHija)) {
                    psHija.setString(1, g.getCodigo());
                    psHija.setString(2, g.getTipoGalaxia());
                    psHija.setDouble(3, g.getDistanciaMpc());
                    psHija.setLong(4, g.getCantidadEstrellas());
                    psHija.executeUpdate();
                }
            }

            conn.commit();
            return true;
        } catch (SQLException ex) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException eRollback) {
                    System.out.println("Error en rollback: " + eRollback.getMessage());
                }
            }
            System.out.println("Error al guardar descubrimiento: " + ex.getMessage());
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException eClose) {
                    System.out.println("Error al cerrar conexion: " + eClose.getMessage());
                }
            }
        }
    }

    @Override
    public Descubrimiento buscarPorCodigo(String codigoBuscado) {
        String sql = "SELECT d.*, emp.nombre AS emp_nombre, emp.telefono AS emp_telefono, " +
                "e.tipo_estrella, e.temperatura_kelvin, e.distancia_km, " +
                "p.tipo_planeta, p.masa_terrestre, p.distancia_ua, " +
                "g.tipo_galaxia, g.distancia_mpc, g.cantidad_estrellas " +
                "FROM descubrimiento d " +
                "JOIN empleado emp ON d.empleado_rut = emp.rut " +
                "LEFT JOIN estrella e ON d.codigo = e.codigo " +
                "LEFT JOIN planeta p ON d.codigo = p.codigo " +
                "LEFT JOIN galaxia g ON d.codigo = g.codigo " +
                "WHERE d.codigo = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoBuscado);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearDescubrimiento(rs);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al buscar descubrimiento: " + ex.getMessage());
        }
        return null;
    }

    @Override
    public List<Descubrimiento> listarTodos() {
        List<Descubrimiento> lista = new ArrayList<>();
        String sql = "SELECT d.*, emp.nombre AS emp_nombre, emp.telefono AS emp_telefono, " +
                "e.tipo_estrella, e.temperatura_kelvin, e.distancia_km, " +
                "p.tipo_planeta, p.masa_terrestre, p.distancia_ua, " +
                "g.tipo_galaxia, g.distancia_mpc, g.cantidad_estrellas " +
                "FROM descubrimiento d " +
                "JOIN empleado emp ON d.empleado_rut = emp.rut " +
                "LEFT JOIN estrella e ON d.codigo = e.codigo " +
                "LEFT JOIN planeta p ON d.codigo = p.codigo " +
                "LEFT JOIN galaxia g ON d.codigo = g.codigo";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Descubrimiento d = mapearDescubrimiento(rs);
                if (d != null) {
                    lista.add(d);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al listar descubrimientos: " + ex.getMessage());
        }
        return lista;
    }

    @Override
    public boolean actualizarEstado(String codigo, String nuevoEstado) {
        String sql = "UPDATE descubrimiento SET estado = ? WHERE codigo = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setString(2, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("Error al actualizar estado: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM descubrimiento WHERE codigo = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("Error al eliminar descubrimiento: " + ex.getMessage());
            return false;
        }
    }

    @Override
    public int contarPorEmpleado(String rutEmpleado) {
        String sql = "SELECT COUNT(*) FROM descubrimiento WHERE empleado_rut = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rutEmpleado);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al contar por empleado: " + ex.getMessage());
        }
        return 0;
    }

    @Override
    public int contarActivosPorTipo(String tipoTabla) {
        String sql = "SELECT COUNT(*) FROM " + tipoTabla + " t " +
                "JOIN descubrimiento d ON t.codigo = d.codigo " +
                "WHERE d.estado != 'Dentro del sistema de datos'";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException ex) {
            System.out.println("Error al contar activos por tipo: " + ex.getMessage());
        }
        return 0;
    }

    private Descubrimiento mapearDescubrimiento(ResultSet rs) throws SQLException {
        Empleado emp = new Empleado(
                rs.getString("empleado_rut"),
                rs.getString("emp_nombre"),
                rs.getInt("emp_telefono")
        );

        String codigo = rs.getString("codigo");
        String nombre = rs.getString("nombre");
        LocalDate fecha = rs.getDate("fecha_creacion").toLocalDate();
        String estado = rs.getString("estado");

        if (rs.getString("tipo_estrella") != null) {
            return new Estrella(codigo, nombre, fecha, estado, emp,
                    rs.getString("tipo_estrella"),
                    rs.getDouble("temperatura_kelvin"),
                    rs.getDouble("distancia_km"));
        } else if (rs.getString("tipo_planeta") != null) {
            return new Planeta(codigo, nombre, fecha, estado, emp,
                    rs.getString("tipo_planeta"),
                    rs.getDouble("masa_terrestre"),
                    rs.getDouble("distancia_ua"));
        } else if (rs.getString("tipo_galaxia") != null) {
            return new Galaxia(codigo, nombre, fecha, estado, emp,
                    rs.getString("tipo_galaxia"),
                    rs.getDouble("distancia_mpc"),
                    rs.getLong("cantidad_estrellas"));
        }
        return null;
    }
}
