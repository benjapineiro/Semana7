package view;

import controller.PedidoDAO;
import model.Pedido;

import javax.swing.*;
import java.awt.*;

public class RegistroPedido extends JFrame {

    private JTextField txtDireccion;
    private JComboBox<String> comboTipo;
    private PedidoDAO pedidoDAO;

    public RegistroPedido() {

        pedidoDAO = new PedidoDAO();

        setTitle("Registrar Pedido");
        setSize(300, 150);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel("Dirección:"));
        txtDireccion = new JTextField();
        add(txtDireccion);

        add(new JLabel("Tipo:"));
        comboTipo = new JComboBox<>(new String[]{"COMIDA", "ENCOMIENDA", "EXPRESS"});
        add(comboTipo);

        JButton btnGuardar = new JButton("Guardar");
        add(new JLabel());
        add(btnGuardar);

        btnGuardar.addActionListener(e -> guardarPedido());
    }

    private void guardarPedido() {

        String direccion = txtDireccion.getText().trim();
        String tipo = (String) comboTipo.getSelectedItem();

        if (direccion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "La dirección es obligatoria.");
            return;
        }

        Pedido pedido = new Pedido(direccion, tipo);
        pedidoDAO.insertarPedido(pedido);

        JOptionPane.showMessageDialog(this, "Pedido guardado correctamente.");
        dispose();
    }
}