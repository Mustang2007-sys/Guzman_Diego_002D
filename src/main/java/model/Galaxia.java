package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Galaxia extends Descubrimiento {
    private String tipoGalaxia;
    private double distanciaMpc;
    private long cantidadEstrellas;

    public Galaxia(String codigo, String nombre, LocalDate fechaCreacion, String estado, Empleado empleado,
                   String tipoGalaxia, double distanciaMpc, long cantidadEstrellas) {
        super(codigo, nombre, fechaCreacion, estado, empleado);
        setTipoGalaxia(tipoGalaxia);
        setDistanciaMpc(distanciaMpc);
        setCantidadEstrellas(cantidadEstrellas);
    }

    @Override
    public double calcularAniosLuz() {
        return distanciaMpc * 3261563.78;
    }

    public String getTipoGalaxia() {
        return tipoGalaxia;
    }

    public void setTipoGalaxia(String tipoGalaxia) {
        ArrayList<String> validos = new ArrayList<>();
        validos.add("Espiral");
        validos.add("Espiral barrada");
        validos.add("Elíptica");
        validos.add("Irregular");

        if (tipoGalaxia == null || !validos.contains(tipoGalaxia)) {
            throw new IllegalArgumentException("Tipo de galaxia no válido.");
        }
        this.tipoGalaxia = tipoGalaxia;
    }

    public double getDistanciaMpc() {
        return distanciaMpc;
    }

    public void setDistanciaMpc(double distanciaMpc) {
        if (distanciaMpc <= 0) {
            throw new IllegalArgumentException("La distancia debe ser mayor a 0.");
        }
        this.distanciaMpc = distanciaMpc;
    }

    public long getCantidadEstrellas() {
        return cantidadEstrellas;
    }

    public void setCantidadEstrellas(long cantidadEstrellas) {
        if (cantidadEstrellas < 1000000L || cantidadEstrellas > 100000000000000L) {
            throw new IllegalArgumentException("La cantidad de estrellas debe estar entre 1 millón y 100 billones.");
        }
        this.cantidadEstrellas = cantidadEstrellas;
    }
}

