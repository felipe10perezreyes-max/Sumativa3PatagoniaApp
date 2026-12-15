package com.actividad.sumativa3patagoniaapp;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class VentanaServicios extends JFrame {
    private final GestorServicios gestor;
    private final JComboBox<String> comboTipo;
    private final JTextField txtCodigo;
    private final JTextField txtNombre;
    private final JTextField txtPrecio;
    private final JTextField txtExtra;
    private final JLabel lblExtra;
    private final JTextArea areaListado;

    public VentanaServicios() {
        gestor = new GestorServicios();

        setTitle("Gestión de Servicios Patagonia - Sumativa 3");
        setSize(680, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel superior de ingreso
        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 8, 8));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Registrar Nuevo Servicio"));

        comboTipo = new JComboBox<>(new String[]{"Tour Termas", "Cabaña Bosque", "Traslado Aeropuerto"});
        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtPrecio = new JTextField();
        txtExtra = new JTextField();
        lblExtra = new JLabel("Sector Termal:");

        comboTipo.addActionListener(e -> actualizarEtiquetaExtra());

        panelFormulario.add(new JLabel("Tipo de Servicio:"));
        panelFormulario.add(comboTipo);
        panelFormulario.add(new JLabel("Código:"));
        panelFormulario.add(txtCodigo);
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Precio Base ($):"));
        panelFormulario.add(txtPrecio);
        panelFormulario.add(lblExtra);
        panelFormulario.add(txtExtra);

        JButton btnAgregar = new JButton("Agregar y Actualizar Lista");
        btnAgregar.addActionListener(e -> registrarServicio());
        panelFormulario.add(new JLabel());
        panelFormulario.add(btnAgregar);

        // Área central de visualización
        areaListado = new JTextArea();
        areaListado.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaListado);
        scroll.setBorder(BorderFactory.createTitledBorder("Servicios Registrados (Polimorfismo + instanceof)"));

        add(panelFormulario, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        actualizarListado();
    }

    private void actualizarEtiquetaExtra() {
        String tipo = (String) comboTipo.getSelectedItem();
        if ("Tour Termas".equals(tipo)) {
            lblExtra.setText("Sector Termal:");
        } else if ("Cabaña Bosque".equals(tipo)) {
            lblExtra.setText("Capacidad (N° personas):");
        } else {
            lblExtra.setText("Tipo de Vehículo:");
        }
    }

    private void registrarServicio() {
        try {
            String tipo = (String) comboTipo.getSelectedItem();
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            String extra = txtExtra.getText().trim();

            if (codigo.isEmpty() || nombre.isEmpty() || extra.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Completa todos los campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double precio = Double.parseDouble(txtPrecio.getText().trim());
            ServicioPatagonia nuevo;

            if ("Tour Termas".equals(tipo)) {
                nuevo = new Tourtemas(codigo, nombre, precio, extra);
            } else if ("Cabaña Bosque".equals(tipo)) {
                int capacidad = Integer.parseInt(extra);
                nuevo = new Cabanabosque(codigo, nombre, precio, capacidad);
            } else {
                nuevo = new TrasladoAeropuerto(codigo, nombre, precio, extra);
            }

            gestor.agregarServicio(nuevo);
            actualizarListado();
            limpiarCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Revisa que Precio (y Capacidad en Cabaña) sean números válidos.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarListado() {
        areaListado.setText(gestor.generarReportePolimorfico());
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtExtra.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaServicios().setVisible(true);
        });
    }
}
