package view;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {

        setTitle("SpeedFast - Sistema de Entregas");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(4, 1, 10, 10));

        JButton btnRegistrarPedido = new JButton("Registrar Pedido");
        JButton btnListarPedidos = new JButton("Listar Pedidos");
        JButton btnRegistrarRepartidor = new JButton("Registrar Repartidor");
        JButton btnRegistrarEntrega = new JButton("Registrar Entrega");

        panelBotones.add(btnRegistrarPedido);
        panelBotones.add(btnListarPedidos);
        panelBotones.add(btnRegistrarRepartidor);
        panelBotones.add(btnRegistrarEntrega);

        add(panelBotones, BorderLayout.CENTER);

        btnRegistrarPedido.addActionListener(e ->
                new RegistroPedido().setVisible(true)
        );

        btnListarPedidos.addActionListener(e ->
                new ListaPedido().setVisible(true)
        );

        btnRegistrarRepartidor.addActionListener(e ->
                new RegistroRepartidor().setVisible(true)
        );

        btnRegistrarEntrega.addActionListener(e ->
                new RegistroEntrega().setVisible(true)
        );
    }
}