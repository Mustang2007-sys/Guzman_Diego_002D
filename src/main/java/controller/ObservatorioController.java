package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import model.Descubrimiento;
import model.Empleado;
import model.Estrella;
import model.Galaxia;
import model.Planeta;
import repository.DescubrimientoRepository;
import repository.EmpleadoRepository;
import java.time.LocalDate;
import java.util.ArrayList;

public class ObservatorioController {

    @FXML
    private TextField txtRutEmp;
    @FXML
    private TextField txtNombreEmp;
    @FXML
    private TextField txtTelefonoEmp;
    @FXML
    private ListView<String> listaEmpleados;

    @FXML
    private ComboBox<String> cmbCategoria;
    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtNombreDesc;
    @FXML
    private DatePicker dpFecha;
    @FXML
    private ComboBox<String> cmbEstado;
    @FXML
    private TextField txtRutResponsable;
    @FXML
    private ComboBox<String> cmbTipoEspecifico;
    @FXML
    private TextField txtDato1;
    @FXML
    private TextField txtDato2;
    @FXML
    private ListView<String> listaDescubrimientos;

    private EmpleadoRepository empRepo = new EmpleadoRepository();
    private DescubrimientoRepository descRepo = new DescubrimientoRepository();
    private ArrayList<Descubrimiento> descubrimientosMemoria = new ArrayList<>();

    @FXML
    public void initialize() {
        cmbCategoria.getItems().addAll("Estrella", "Planeta", "Galaxia");
        cmbEstado.getItems().addAll("Explorando", "Clasificado", "Dentro del sistema de datos");
        cargarEmpleados();
        cargarDescubrimientos();
    }

    @FXML
    private void cambiarCategoria() {
        cmbTipoEspecifico.getItems().clear();
        String cat = cmbCategoria.getValue();
        if ("Estrella".equals(cat)) {
            cmbTipoEspecifico.getItems().addAll("Enana amarilla", "Gigante roja", "Supergigante", "Enana blanca", "Estrella de neutrones");
            txtDato1.setPromptText("Temperatura (2000 - 50000 K)");
            txtDato2.setPromptText("Distancia (km)");
        } else if ("Planeta".equals(cat)) {
            cmbTipoEspecifico.getItems().addAll("Habitable", "No habitable", "Planeta errante");
            txtDato1.setPromptText("Masa terrestre (0.01 - 4000)");
            txtDato2.setPromptText("Distancia (UA)");
        } else if ("Galaxia".equals(cat)) {
            cmbTipoEspecifico.getItems().addAll("Espiral", "Espiral barrada", "Elíptica", "Irregular");
            txtDato1.setPromptText("Cant. Estrellas (1M - 100B)");
            txtDato2.setPromptText("Distancia (Mpc)");
        }
    }

    @FXML
    private void registrarEmpleado() {
        try {
            String rut = txtRutEmp.getText();
            String nombre = txtNombreEmp.getText();
            int telefono = Integer.parseInt(txtTelefonoEmp.getText());

            Empleado emp = new Empleado(rut, nombre, telefono);
            empRepo.registrarEmpleado(emp);
            cargarEmpleados();
            limpiarEmpleado();
        } catch (NumberFormatException e) {
            mostrarAlerta("El teléfono debe ser un número entero válido.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(e.getMessage());
        }
    }

    @FXML
    private void registrarDescubrimiento() {
        try {
            String cat = cmbCategoria.getValue();
            if (cat == null) {
                mostrarAlerta("Debe seleccionar una categoría (Estrella, Planeta o Galaxia).");
                return;
            }

            String codigo = txtCodigo.getText();
            String nombre = txtNombreDesc.getText();
            LocalDate fecha = dpFecha.getValue();
            String estado = cmbEstado.getValue();
            String rutEmp = txtRutResponsable.getText();
            String tipoEsp = cmbTipoEspecifico.getValue();

            Empleado emp = empRepo.buscarPorRut(rutEmp);
            if (emp == null) {
                mostrarAlerta("No existe un empleado registrado con ese RUT.");
                return;
            }

            Descubrimiento nuevo = null;
            if ("Estrella".equals(cat)) {
                double temp = Double.parseDouble(txtDato1.getText());
                double distKm = Double.parseDouble(txtDato2.getText());
                nuevo = new Estrella(codigo, nombre, fecha, estado, emp, tipoEsp, temp, distKm);
            } else if ("Planeta".equals(cat)) {
                double masa = Double.parseDouble(txtDato1.getText());
                double distUa = Double.parseDouble(txtDato2.getText());
                nuevo = new Planeta(codigo, nombre, fecha, estado, emp, tipoEsp, masa, distUa);
            } else if ("Galaxia".equals(cat)) {
                long cantEst = Long.parseLong(txtDato1.getText());
                double distMpc = Double.parseDouble(txtDato2.getText());
                nuevo = new Galaxia(codigo, nombre, fecha, estado, emp, tipoEsp, distMpc, cantEst);
            }

            descRepo.registrarDescubrimiento(nuevo);
            cargarDescubrimientos();
            limpiarDescubrimiento();
        } catch (NumberFormatException e) {
            mostrarAlerta("Verifique que los campos numéricos tengan valores válidos.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(e.getMessage());
        }
    }

    @FXML
    private void actualizarEstado() {
        int indice = listaDescubrimientos.getSelectionModel().getSelectedIndex();
        String nuevoEstado = cmbEstado.getValue();
        if (indice < 0 || nuevoEstado == null) {
            mostrarAlerta("Seleccione un descubrimiento de la lista y un nuevo estado.");
            return;
        }
        try {
            Descubrimiento d = descubrimientosMemoria.get(indice);
            descRepo.cambiarEstado(d.getCodigo(), nuevoEstado);
            cargarDescubrimientos();
        } catch (IllegalArgumentException e) {
            mostrarAlerta(e.getMessage());
        }
    }

    @FXML
    private void eliminarDescubrimiento() {
        int indice = listaDescubrimientos.getSelectionModel().getSelectedIndex();
        if (indice < 0) {
            mostrarAlerta("Seleccione un descubrimiento de la lista para eliminar.");
            return;
        }
        try {
            Descubrimiento d = descubrimientosMemoria.get(indice);
            descRepo.eliminar(d.getCodigo());
            cargarDescubrimientos();
        } catch (IllegalArgumentException e) {
            mostrarAlerta(e.getMessage());
        }
    }

    private void cargarEmpleados() {
        listaEmpleados.getItems().clear();
        ArrayList<Empleado> lista = empRepo.obtenerTodos();
        for (Empleado e : lista) {
            listaEmpleados.getItems().add(e.getRut() + " - " + e.getNombre() + " (Tel: " + e.getTelefono() + ")");
        }
    }

    private void cargarDescubrimientos() {
        listaDescubrimientos.getItems().clear();
        descubrimientosMemoria = descRepo.obtenerTodos();
        for (Descubrimiento d : descubrimientosMemoria) {
            listaDescubrimientos.getItems().add(d.toString());
        }
    }

    @FXML
    private void limpiarEmpleado() {
        txtRutEmp.clear();
        txtNombreEmp.clear();
        txtTelefonoEmp.clear();
    }

    @FXML
    private void limpiarDescubrimiento() {
        txtCodigo.clear();
        txtNombreDesc.clear();
        dpFecha.setValue(null);
        txtRutResponsable.clear();
        txtDato1.clear();
        txtDato2.clear();
    }

    private void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error de Validación");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
