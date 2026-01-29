package views;

import controllers.AlumnoController;
import models.AlumnoModel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.awt.*;

public class AlumnoView extends JFrame {
    private JTable tabla;
    private DefaultTableModel modelo;
    private AlumnoController controller;

    public AlumnoView() {
        controller = new AlumnoController(this);
        setTitle("Modelo Dual");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        modelo = new DefaultTableModel(
                new String[] { "Matricula", "Nombre", "Apellido P", "Apellido M", "Correo", "Empresa" }, 0);
        tabla = new JTable(modelo);

        JButton btnCrear = new JButton("Añadir");
        btnCrear.addActionListener(e -> controller.crear());

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila != -1) {
                String matricula = (String) modelo.getValueAt(fila, 0);
                controller.eliminar(matricula);
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona un alumno de la tabla");
            }
        });

        JButton btnEditar = new JButton("Editar");
        btnEditar.addActionListener(e -> {
            int row = tabla.getSelectedRow();
            if (row != -1) {
                controller.actualizar(getAlumnoSeleccionado(row));
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un alumno");
            }
        });

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        JPanel panelBotones = new JPanel();
        panelBotones.add(btnCrear);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.SOUTH);

        controller.cargar();
        setVisible(true);
    }

    public void cargarTabla(List<AlumnoModel> lista) {
        modelo.setRowCount(0);
        for (AlumnoModel a : lista) {
            modelo.addRow(new Object[] {
                    a.getMatricula(),
                    a.getNombre(),
                    a.getApellidoPaterno(),
                    a.getApellidoMaterno(),
                    a.getCorreo(),
                    a.getIdEmpresa()
            });
        }
    }

    private AlumnoModel getAlumnoSeleccionado(int row) {
        AlumnoModel a = new AlumnoModel();
        a.setMatricula((String) modelo.getValueAt(row, 0));
        a.setNombre((String) modelo.getValueAt(row, 1));
        a.setApellidoPaterno((String) modelo.getValueAt(row, 2));
        a.setApellidoMaterno((String) modelo.getValueAt(row, 3));
        a.setCorreo((String) modelo.getValueAt(row, 4));
        a.setIdEmpresa((Integer) modelo.getValueAt(row, 5));
        return a;
    }

    public AlumnoModel mostrarFormulario(AlumnoModel alumno) {
        JTextField txtNombre = new JTextField(alumno.getNombre());
        JTextField txtApeP = new JTextField(alumno.getApellidoPaterno());
        JTextField txtApeM = new JTextField(alumno.getApellidoMaterno());
        JTextField txtCorreo = new JTextField(alumno.getCorreo());
        JTextField txtEmpresa = new JTextField(String.valueOf(alumno.getIdEmpresa()));

        Object[] campos = {
                "Nombre:", txtNombre,
                "Apellido Paterno:", txtApeP,
                "Apellido Paterno:", txtApeM,
                "Correo:", txtCorreo,
                "Empresa:", txtEmpresa,
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Editar Alumno: " + alumno.getMatricula(),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcion == JOptionPane.OK_OPTION) {
            alumno.setNombre(txtNombre.getText());
            alumno.setApellidoPaterno(txtApeP.getText());
            alumno.setApellidoMaterno(txtApeM.getText());
            alumno.setCorreo(txtCorreo.getText());
            alumno.setIdEmpresa(Integer.parseInt(txtEmpresa.getText()));
            return alumno;
        }
        return null;
    }
}
