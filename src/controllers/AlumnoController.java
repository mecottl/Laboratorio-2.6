package controllers;

import dao.AlumnoDAO;
import db.Conexion;
import models.AlumnoModel; 
import views.AlumnoView;
import javax.swing.JOptionPane;

import java.sql.*;
import java.util.List;

public class AlumnoController {
    private AlumnoDAO dao;
    private AlumnoView view;

    public AlumnoController(AlumnoView view) {
        this.view = view;
        this.dao = new AlumnoDAO();
    }

    public void cargar() {
        try {
            List<AlumnoModel> lista = dao.listar();
            view.cargarTabla(lista);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error al cargar: " + e.getMessage());
        }
    }

    public void insertar(AlumnoModel a) throws SQLException {
        String sql = "INSERT INTO alumnos (Matricula, Nombre, ApellidoPaterno, ApellidoMaterno, Correo, idEmpresa) VALUES (?,?,?,?,?,?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, a.getMatricula());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getApellidoPaterno());
            ps.setString(4, a.getApellidoMaterno());
            ps.setString(5, a.getCorreo());

            if (a.getIdEmpresa() == null) {
                ps.setNull(6, Types.INTEGER);
            } else {
                ps.setInt(6, a.getIdEmpresa());
            }

            ps.executeUpdate();
        }
    }

    public void eliminar(String matricula) {
        int confirmar = JOptionPane.showConfirmDialog(view, "¿Eliminar alumno " + matricula + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            try {
                dao.eliminar(matricula);
                cargar();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(view, "Error al eliminar: " + e.getMessage());            
            }
        }
    }

    public void actualizar(AlumnoModel alumno) {
        if (alumno == null ) return;

        AlumnoModel editado = view.mostrarFormulario(alumno);

        if (editado != null) {
            try {
                dao.actualizar(editado);
                JOptionPane.showMessageDialog(view, "Alumno Actualizado");
                cargar();
            } catch (Exception e ) {
                JOptionPane.showMessageDialog(view, "Error al actualizar" + e.getMessage());
            }

        }
        
    }
}