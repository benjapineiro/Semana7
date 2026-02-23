package view;

import controller.*;
import model.*;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class RegistroEntrega extends JFrame {

    private JComboBox<Pedido> comboPedido;
    private JComboBox<Repartidor> comboRepartidor;

    private PedidoDAO pedidoDAO;
    private RepartidorDAO repartidorDAO;
    private EntregaDAO entregaDAO;

    public RegistroEntrega() {

        pedidoDAO = new PedidoDAO();
        repartidorDAO = new RepartidorDAO();
        entregaDAO = new EntregaDAO();

        setTitle("Registrar Entrega");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel("Pedido:"));
        comboPedido = new JComboBox<>();
        add(comboPedido);

        add(new JLabel("Repartidor:"));
        comboRepartidor = new JComboBox<>();
        add(comboRepartidor);

        JButton btnGuardar = new JButton("Guardar");
        add(new JLabel());
        add(btnGuardar);

        cargarDatos();

        btnGuardar.addActionListener(e -> guardar());
    }

    private void cargarDatos() {

        List<Pedido> pedidos = pedidoDAO.obtenerPedidos();
        for (Pedido p : pedidos) {
            comboPedido.addItem(p);
        }

        List<Repartidor> repartidores = repartidorDAO.listarTodos();
        for (Repartidor r : repartidores) {
            comboRepartidor.addItem(r);
        }
    }

    private void guardar() {

        Pedido pedido = (Pedido) comboPedido.getSelectedItem();
        Repartidor repartidor = (Repartidor) comboRepartidor.getSelectedItem();

        if (pedido == null || repartidor == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar pedido y repartidor.");
            return;
        }

        Entrega entrega = new Entrega(
                pedido.getId(),
                repartidor.getId(),
                LocalDate.now(),
                LocalTime.now()
        );

        entregaDAO.insertar(entrega);

        JOptionPane.showMessageDialog(this, "Entrega registrada.");
        dispose();
    }
}