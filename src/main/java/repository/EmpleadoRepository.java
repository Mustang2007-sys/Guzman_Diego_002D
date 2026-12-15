package repository;

import dao.EmpleadoDAO;
import dao.EmpleadoDAOImpl;
import model.Empleado;
import java.util.ArrayList;

public class EmpleadoRepository {
    private EmpleadoDAO empleadoDAO;

    public EmpleadoRepository() {
        this.empleadoDAO = new EmpleadoDAOImpl();
    }

    public void registrarEmpleado(Empleado empleado) {
        if (empleadoDAO.buscarPorRut(empleado.getRut()) != null) {
            throw new IllegalArgumentException("Ya existe un empleado con ese RUT.");
        }
        if (!empleadoDAO.guardar(empleado)) {
            throw new IllegalArgumentException("No se pudo guardar el empleado en la base de datos.");
        }
    }

    public ArrayList<Empleado> obtenerTodos() {
        return empleadoDAO.listarTodos();
    }

    public Empleado buscarPorRut(String rut) {
        return empleadoDAO.buscarPorRut(rut);
    }
}
