package com.actividad.sumativa3patagoniaapp;

public class TrasladoAeropuerto extends ServicioPatagonia {
    private String tipoVehiculo;

    public TrasladoAeropuerto(String codigo, String nombre, double precioBase, String tipoVehiculo) {
        super(codigo, nombre, precioBase);
        this.tipoVehiculo = tipoVehiculo;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public String obtenerInfoRuta() {
        return "Traslado privado en " + tipoVehiculo;
    }

    @Override
    public String generarResumenReserva() {
        return "[Traslado Aeropuerto] " + super.generarResumenReserva() + " | Vehículo: " + tipoVehiculo;
    }
}
