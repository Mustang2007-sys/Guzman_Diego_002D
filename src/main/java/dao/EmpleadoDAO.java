package dao;

import model.Empleado;
import java.util.ArrayList;

public interface EmpleadoDAO {
    boolean guardar(Empleado empleado);
    Empleado buscarPorRut(String rut);
    ArrayList<Empleado> listarTodos();
    boolean actualizar(Empleado empleado);
    boolean eliminar(String rut);
}

