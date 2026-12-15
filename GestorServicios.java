package com.actividad.sumativa3patagoniaapp;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {
    private final List<ServicioPatagonia> listaServicios;

    public GestorServicios() {
        this.listaServicios = new ArrayList<>();
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        listaServicios.add(new Tourtemas("TR-01", "Termas Geométricas Full Day", 45000, "Coñaripe"));
        listaServicios.add(new Tourtemas("TR-02", "Termas del Sol", 38000, "Puelo"));
        listaServicios.add(new Cabanabosque("CB-01", "Refugio Arrayán", 85000, 4));
        listaServicios.add(new Cabanabosque("CB-02", "Cabaña Mirador Volcán", 110000, 6));
        listaServicios.add(new TrasladoAeropuerto("TA-01", "Transfer El Tepual - Puerto Varas", 25000, "Van Ejecutiva"));
    }

    public void agregarServicio(ServicioPatagonia servicio) {
        listaServicios.add(servicio);
    }

    public List<ServicioPatagonia> getListaServicios() {
        return listaServicios;
    }

    // Aplica polimorfismo y diferencia comportamientos con instanceof
    public String generarReportePolimorfico() {
        StringBuilder sb = new StringBuilder();
        for (ServicioPatagonia servicio : listaServicios) {
            sb.append(servicio.generarResumenReserva()).append("\n");

            if (servicio instanceof Tourtemas tour) {
                sb.append("   -> Detalle: ").append(tour.obtenerBeneficioTermal()).append("\n");
            } else if (servicio instanceof Cabanabosque cabana) {
                sb.append("   -> Detalle: ").append(cabana.obtenerDetalleAlojamiento()).append("\n");
            } else if (servicio instanceof TrasladoAeropuerto traslado) {
                sb.append("   -> Detalle: ").append(traslado.obtenerInfoRuta()).append("\n");
            }
        }
        return sb.toString();
    }
}
