package repository;

import dao.DescubrimientoDAO;
import dao.DescubrimientoDAOImpl;
import model.Descubrimiento;
import model.Estrella;
import model.Galaxia;
import model.Planeta;
import java.util.ArrayList;

public class DescubrimientoRepository {
    private DescubrimientoDAO descubrimientoDAO;

    public DescubrimientoRepository() {
        this.descubrimientoDAO = new DescubrimientoDAOImpl();
    }

    public void registrarDescubrimiento(Descubrimiento d) {
        if (descubrimientoDAO.buscarPorCodigo(d.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe un descubrimiento con ese código.");
        }

        int totalEmpleado = descubrimientoDAO.contarPorEmpleado(d.getEmpleado().getRut());
        if (totalEmpleado >= 15) {
            throw new IllegalArgumentException("El empleado ya alcanzó el máximo de 15 descubrimientos.");
        }

        String tablaTipo = "";
        if (d instanceof Estrella) {
            tablaTipo = "estrella";
        } else if (d instanceof Planeta) {
            tablaTipo = "planeta";
        } else if (d instanceof Galaxia) {
            tablaTipo = "galaxia";
        }

        int totalActivosTipo = descubrimientoDAO.contarActivosPorTipo(tablaTipo);
        if (totalActivosTipo >= 50) {
            throw new IllegalArgumentException("Se alcanzó el límite de 50 registros activos para este tipo de cuerpo.");
        }

        if (!descubrimientoDAO.guardar(d)) {
            throw new IllegalArgumentException("Error al guardar el descubrimiento en la base de datos.");
        }
    }

    public ArrayList<Descubrimiento> obtenerTodos() {
        return new ArrayList<>(descubrimientoDAO.listarTodos());
    }


    public void cambiarEstado(String codigo, String nuevoEstado) {
        if (!descubrimientoDAO.actualizarEstado(codigo, nuevoEstado)) {
            throw new IllegalArgumentException("No se pudo actualizar el estado.");
        }
    }

    public void eliminar(String codigo) {
        if (!descubrimientoDAO.eliminar(codigo)) {
            throw new IllegalArgumentException("No se pudo eliminar el descubrimiento.");
        }
    }
}
