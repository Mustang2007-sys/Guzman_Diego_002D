package model;

public class Empleado {
    private String rut;
    private String nombre;
    private int telefono;

    public Empleado(String rut, String nombre, int telefono) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT es obligatorio.");
        }
        this.rut = rut;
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

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if (telefono < 900000000 || telefono > 999999999) {
            throw new IllegalArgumentException("El teléfono debe tener 9 dígitos y empezar con 9.");
        }
        this.telefono = telefono;
    }
}

