package com.actividad.sumativa3patagoniaapp;

public class Cabanabosque extends ServicioPatagonia {
    private int capacidadPersonas;

    public Cabanabosque(String codigo, String nombre, double precioBase, int capacidadPersonas) {
        super(codigo, nombre, precioBase);
        this.capacidadPersonas = capacidadPersonas;
    }

    public int getCapacidadPersonas() {
        return capacidadPersonas;
    }

    public void setCapacidadPersonas(int capacidadPersonas) {
        this.capacidadPersonas = capacidadPersonas;
    }

    public String obtenerDetalleAlojamiento() {
        return "Cabaña equipada para " + capacidadPersonas + " personas";
    }

    @Override
    public String generarResumenReserva() {
        return "[Cabaña Bosque] " + super.generarResumenReserva() + " | Capacidad: " + capacidadPersonas + " pers.";
    }
}
