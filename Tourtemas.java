package com.actividad.sumativa3patagoniaapp;

public class Tourtemas extends ServicioPatagonia {
    private String sectorTermal;

    public Tourtemas(String codigo, String nombre, double precioBase, String sectorTermal) {
        super(codigo, nombre, precioBase);
        this.sectorTermal = sectorTermal;
    }

    public String getSectorTermal() {
        return sectorTermal;
    }

    public void setSectorTermal(String sectorTermal) {
        this.sectorTermal = sectorTermal;
    }

    public String obtenerBeneficioTermal() {
        return "Incluye acceso a pozones naturales en " + sectorTermal;
    }

    @Override
    public String generarResumenReserva() {
        return "[Tour Termas] " + super.generarResumenReserva() + " | Sector: " + sectorTermal;
    }
}
