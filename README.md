# Sumativa3PatagoniaApp - Actividad Sumativa 3

## Descripción del proyecto
Aplicación desarrollada en Java (Apache NetBeans / Maven) para la gestión de servicios turísticos de la Patagonia (`TourTermas`, `CabañaBosque` y `TrasladoAeropuerto`) a partir de una superclase común (`ServicioPatagonia`) que implementa la interfaz `Reservable`.

El sistema integra una colección genérica `List<ServicioPatagonia>` en `GestorServicios`, aplica polimorfismo y utiliza el operador `instanceof` para diferenciar comportamientos específicos de cada subclase, todo conectado a una interfaz gráfica en Swing (`VentanaServicios`).

## Estructura de clases (`com.actividad.sumativa3patagoniaapp`)
- `ServicioPatagonia.java`: Define la interfaz de paquete `Reservable` y la superclase `ServicioPatagonia` con atributos y métodos comunes.
- `Tourtemas.java`: Subclase de `ServicioPatagonia` con atributo `sectorTermal` y comportamiento específico.
- `Cabanabosque.java`: Subclase de `ServicioPatagonia` con atributo `capacidadPersonas` y comportamiento específico.
- `TrasladoAeropuerto.java`: Subclase de `ServicioPatagonia` con atributo `tipoVehiculo` y comportamiento específico.
- `GestorServicios.java`: Administra la colección `List<ServicioPatagonia>` con servicios precargados, permite agregar nuevos registros y genera el reporte polimórfico mediante `instanceof`.
- `VentanaServicios.java`: Interfaz gráfica (Swing) y punto de entrada (`main`) para registrar y visualizar servicios.

## Instrucciones para compilar y ejecutar
1. Abrir el proyecto **Sumativa3PatagoniaApp** en Apache NetBeans (JDK 25 / Maven).
2. Verificar que la clase principal configurada sea `com.actividad.sumativa3patagoniaapp.VentanaServicios`.
3. Ejecutar **Clean and Build** y luego **Run Project** (`F6`) (o ejecutar `VentanaServicios.java` directamente).
