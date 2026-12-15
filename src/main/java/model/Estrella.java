package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Estrella extends Descubrimiento {
    private String tipoEstrella;
    private double temperaturaKelvin;
    private double distanciaKm;

    public Estrella(String codigo, String nombre, LocalDate fechaCreacion, String estado, Empleado empleado,
                    String tipoEstrella, double temperaturaKelvin, double distanciaKm) {
        super(codigo, nombre, fechaCreacion, estado, empleado);
        setTipoEstrella(tipoEstrella);
        setTemperaturaKelvin(temperaturaKelvin);
        setDistanciaKm(distanciaKm);
    }

    @Override
    public double calcularAniosLuz() {
        return distanciaKm / 9.461e12;
    }

    public String getTipoEstrella() {
        return tipoEstrella;
    }

    public void setTipoEstrella(String tipoEstrella) {
        ArrayList<String> validos = new ArrayList<>();
        validos.add("Enana amarilla");
        validos.add("Gigante roja");
        validos.add("Supergigante");
        validos.add("Enana blanca");
        validos.add("Estrella de neutrones");

        if (tipoEstrella == null || !validos.contains(tipoEstrella)) {
            throw new IllegalArgumentException("Tipo de estrella no válido.");
        }
        this.tipoEstrella = tipoEstrella;
    }

    public double getTemperaturaKelvin() {
        return temperaturaKelvin;
    }

    public void setTemperaturaKelvin(double temperaturaKelvin) {
        if (temperaturaKelvin < 2000 || temperaturaKelvin > 50000) {
            throw new IllegalArgumentException("La temperatura debe estar entre 2.000 y 50.000 K.");
        }
        this.temperaturaKelvin = temperaturaKelvin;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        if (distanciaKm <= 0) {
            throw new IllegalArgumentException("La distancia debe ser mayor a 0.");
        }
        this.distanciaKm = distanciaKm;
    }
}
