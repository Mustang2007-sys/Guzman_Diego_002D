package model;

import java.time.LocalDate;
import java.util.ArrayList;

public abstract class Descubrimiento {
    private String codigo;
    private String nombre;
    private LocalDate fechaCreacion;
    private String estado;
    private Empleado empleado;

    public Descubrimiento(String codigo, String nombre, LocalDate fechaCreacion, String estado, Empleado empleado) {
        setCodigo(codigo);
        setNombre(nombre);
        setFechaCreacion(fechaCreacion);
        setEstado(estado);
        setEmpleado(empleado);
    }

    public abstract double calcularAniosLuz();

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.length() != 7 || codigo.charAt(3) != '-') {
            throw new IllegalArgumentException("El código debe tener formato XXX-000.");
        }
        for (int i = 0; i < 3; i++) {
            char c = codigo.charAt(i);
            if (!Character.isLetter(c) || !Character.isUpperCase(c)) {
                throw new IllegalArgumentException("Los primeros 3 caracteres deben ser letras mayúsculas.");
            }
        }
        for (int i = 4; i < 7; i++) {
            if (!Character.isDigit(codigo.charAt(i))) {
                throw new IllegalArgumentException("Los últimos 3 caracteres deben ser números.");
            }
        }
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        this.nombre = nombre;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        if (fechaCreacion == null) {
            throw new IllegalArgumentException("La fecha de creación es obligatoria.");
        }
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        ArrayList<String> validos = new ArrayList<>();
        validos.add("Explorando");
        validos.add("Clasificado");
        validos.add("Dentro del sistema de datos");

        if (estado == null || !validos.contains(estado)) {
            throw new IllegalArgumentException("Estado de descubrimiento no válido.");
        }
        this.estado = estado;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado responsable es obligatorio.");
        }
        this.empleado = empleado;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " | Estado: " + estado +
                " | Resp: " + empleado.getNombre() +
                " | Distancia: " + String.format("%.2f", calcularAniosLuz()) + " años luz";
    }
}

