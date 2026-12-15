package com.actividad.sumativa3patagoniaapp;

interface Reservable {
    String generarResumenReserva();
}

public class ServicioPatagonia implements Reservable {
    private String codigo;
    private String nombre;
    private double precioBase;

    public ServicioPatagonia(String codigo, String nombre, double precioBase) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    @Override
    public String generarResumenReserva() {
        return "[" + codigo + "] " + nombre + " - $" + precioBase;
    }

    @Override
    public String toString() {
        return generarResumenReserva();
    }
}
