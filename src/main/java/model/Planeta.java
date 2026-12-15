package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Planeta extends Descubrimiento {
    private String tipoPlaneta;
    private double masaTerrestre;
    private double distanciaUa;

    public Planeta(String codigo, String nombre, LocalDate fechaCreacion, String estado, Empleado empleado,
                   String tipoPlaneta, double masaTerrestre, double distanciaUa) {
        super(codigo, nombre, fechaCreacion, estado, empleado);
        setTipoPlaneta(tipoPlaneta);
        setMasaTerrestre(masaTerrestre);
        setDistanciaUa(distanciaUa);
    }

    @Override
    public double calcularAniosLuz() {
        return distanciaUa / 63241.077;
    }

    public String getTipoPlaneta() {
        return tipoPlaneta;
    }

    public void setTipoPlaneta(String tipoPlaneta) {
        ArrayList<String> validos = new ArrayList<>();
        validos.add("Habitable");
        validos.add("No habitable");
        validos.add("Planeta errante");

        if (tipoPlaneta == null || !validos.contains(tipoPlaneta)) {
            throw new IllegalArgumentException("Tipo de planeta no válido.");
        }
        this.tipoPlaneta = tipoPlaneta;
    }

    public double getMasaTerrestre() {
        return masaTerrestre;
    }

    public void setMasaTerrestre(double masaTerrestre) {
        if (masaTerrestre < 0.01 || masaTerrestre > 4000) {
            throw new IllegalArgumentException("La masa debe estar entre 0,01 y 4.000 masas terrestres.");
        }
        this.masaTerrestre = masaTerrestre;
    }

    public double getDistanciaUa() {
        return distanciaUa;
    }

    public void setDistanciaUa(double distanciaUa) {
        if (distanciaUa <= 0) {
            throw new IllegalArgumentException("La distancia debe ser mayor a 0.");
        }
        this.distanciaUa = distanciaUa;
    }
}
