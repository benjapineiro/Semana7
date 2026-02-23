package view;

import controller.RepartidorDAO;
import model.Repartidor;

import javax.swing.*;
import java.awt.*;

public class RegistroRepartidor extends JFrame {

    private JTextField txtNombre;
    private RepartidorDAO repartidorDAO;

    public RegistroRepartidor() {

        repartidorDAO = new RepartidorDAO();

        setTitle("Registrar Repartidor");
        setSize(300, 150);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2, 2, 5, 5));

        add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        add(txtNombre);

        JButton btnGuardar = new JButton("Guardar");
        add(new JLabel());
        add(btnGuardar);

        btnGuardar.addActionListener(e -> guardar());
    }

    private void guardar() {

        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio.");
            return;
        }

        repartidorDAO.insertar(new Repartidor(nombre));
        JOptionPane.showMessageDialog(this, "Repartidor guardado.");
        dispose();
    }
}