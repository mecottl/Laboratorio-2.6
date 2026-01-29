package views;

import controllers.MenuController;

import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {

    private JButton btnAlumnos;
    private JButton btnEmpresas;

    public MenuView() {
        setTitle("Menú Principal");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initComponents();

        setVisible(true);
    }

    private void initComponents() {
        MenuController controller = new MenuController(this);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 30));
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("MENÚ");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        btnAlumnos = new JButton("Gestión de Alumnos");
        btnEmpresas = new JButton("Gestión de Empresas");

        estiloBoton(btnAlumnos);
        estiloBoton(btnEmpresas);

        btnAlumnos.addActionListener(e -> controller.abrirAlumnos());

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblTitulo, gbc);

        gbc.gridy++;
        panel.add(btnAlumnos, gbc);

        gbc.gridy++;
        panel.add(btnEmpresas, gbc);

        add(panel);
    }

    private void estiloBoton(JButton btn) {
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground( Color.decode("#2e2e2e"));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(220, 40));
    }
}
