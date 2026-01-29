package views;

import controllers.StartController;
import javax.swing.*;
import java.awt.*;

public class StartView extends JFrame {

    private JButton btnIniciar;
    private StartController controller;

    public StartView() {
        controller = new StartController(this);

        setTitle("Modelo DUAL");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();

        setVisible(true);
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.decode("#1e1e1e"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; 
        gbc.gridy = 0; 
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel title = new JLabel("Modelo DUAL");
        title.setFont(new Font("Arial", Font.BOLD, 42));
        title.setForeground(Color.decode("#D9D9D9"));
        panel.add(title, gbc);

        gbc.gridy = 1;
        
        btnIniciar = new JButton("Iniciar");
        btnIniciar.setPreferredSize(new Dimension(150, 40)); 
        btnIniciar.setBackground(Color.decode("#2e2e2e"));
        btnIniciar.setForeground(Color.decode("#D9D9D9"));
        btnIniciar.setFocusPainted(false);
        btnIniciar.addActionListener(e -> controller.iniciar());

        panel.add(btnIniciar, gbc);
        add(panel);
    }
}