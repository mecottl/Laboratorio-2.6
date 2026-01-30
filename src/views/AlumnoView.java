package views;

import controllers.AlumnoController;
import models.AlumnoModel;
import models.EmpresaModel;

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
                new String[] { "Matricula", "Nombre", "Apellido P", "Apellido M", "Correo", "Empresa", "idEmpresa" },
                0);
        tabla = new JTable(modelo);
        tabla.getColumnModel().getColumn(6).setMinWidth(0);
        tabla.getColumnModel().getColumn(6).setMaxWidth(0);
        tabla.getColumnModel().getColumn(6).setWidth(0);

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
                    a.getNombreEmpresa(),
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
        a.setNombreEmpresa(modelo.getValueAt(row, 5).toString());
        a.setIdEmpresa((Integer) modelo.getValueAt(row, 6));
        return a;
    }

    public AlumnoModel mostrarFormulario(AlumnoModel alumno, List<EmpresaModel> empresas) {
        JTextField txtNombre = new JTextField(alumno.getNombre());
        JTextField txtApeP = new JTextField(alumno.getApellidoPaterno());
        JTextField txtApeM = new JTextField(alumno.getApellidoMaterno());
        JTextField txtCorreo = new JTextField(alumno.getCorreo());
        JComboBox<EmpresaModel> comboEmpresas = new JComboBox<>(
                new DefaultComboBoxModel<>(empresas.toArray(new EmpresaModel[0])));

        for (EmpresaModel e : empresas) {
            if (e.getId() == alumno.getIdEmpresa()) {
                comboEmpresas.setSelectedItem(e);
                break;
            }
        }

        Object[] campos = {
                "Nombre:", txtNombre,
                "Apellido Paterno:", txtApeP,
                "Apellido Materno:", txtApeM,
                "Correo:", txtCorreo,
                "Empresa:", comboEmpresas
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Editar Alumno: " + alumno.getMatricula(),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcion == JOptionPane.OK_OPTION) {
            alumno.setNombre(txtNombre.getText());
            alumno.setApellidoPaterno(txtApeP.getText());
            alumno.setApellidoMaterno(txtApeM.getText());
            alumno.setCorreo(txtCorreo.getText());
            EmpresaModel emp = (EmpresaModel) comboEmpresas.getSelectedItem();
            if (emp != null) {
                alumno.setIdEmpresa(emp.getId());
            }
            return alumno;
        }
        return null;
    }

    public AlumnoModel crearAlumno(AlumnoModel alumno, List<EmpresaModel> empresas) {
        JTextField txtMatricula = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtApeP = new JTextField();
        JTextField txtApeM = new JTextField();
        JTextField txtCorreo = new JTextField();
        JComboBox<EmpresaModel> comboEmpresas = new JComboBox<>(
                new DefaultComboBoxModel<>(empresas.toArray(new EmpresaModel[0])));

        Object[] campos = {
                "Matrícula:", txtMatricula,
                "Nombre:", txtNombre,
                "Apellido Paterno:", txtApeP,
                "Apellido Materno:", txtApeM,
                "Correo:", txtCorreo,
                "Empresa:", comboEmpresas
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Nuevo Alumno",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcion == JOptionPane.OK_OPTION) {
            alumno.setMatricula(txtMatricula.getText());
            alumno.setNombre(txtNombre.getText());
            alumno.setApellidoPaterno(txtApeP.getText());
            alumno.setApellidoMaterno(txtApeM.getText());
            alumno.setCorreo(txtCorreo.getText());
            EmpresaModel emp = (EmpresaModel) comboEmpresas.getSelectedItem();
            alumno.setIdEmpresa(emp != null ? emp.getId() : null);
            return alumno;
        }
        return null;
    }
}
