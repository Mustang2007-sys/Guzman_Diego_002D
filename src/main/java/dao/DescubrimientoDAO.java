package dao;

import model.Descubrimiento;
import java.util.List;

public interface DescubrimientoDAO {
    boolean guardar(Descubrimiento descubrimiento);
    Descubrimiento buscarPorCodigo(String codigo);
    List<Descubrimiento> listarTodos();
    boolean actualizarEstado(String codigo, String nuevoEstado);
    boolean eliminar(String codigo);
    int contarPorEmpleado(String rutEmpleado);
    int contarActivosPorTipo(String tipoTabla);

}
