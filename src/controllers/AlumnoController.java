package controllers;

import dao.AlumnoDAO;
import dao.EmpresaDAO;
import models.AlumnoModel;
import models.EmpresaModel;
import views.AlumnoView;
import javax.swing.JOptionPane;
import java.util.List;

public class AlumnoController {
    private AlumnoDAO dao;
    private AlumnoView view;
    private EmpresaDAO empresaDao;

    public AlumnoController(AlumnoView view) {
        this.view = view;
        this.dao = new AlumnoDAO();
        this.empresaDao = new EmpresaDAO(); 
    }

    public void cargar() {
        try {
            List<AlumnoModel> lista = dao.listar();
            view.cargarTabla(lista);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error al cargar: " + e.getMessage());
        }
    }

    public void crear() {
        try {
            List<EmpresaModel> empresas = empresaDao.listarEmpresas();
            
            AlumnoModel nuevoAlumno = new AlumnoModel();
            
            AlumnoModel datos = view.crearAlumno(nuevoAlumno, empresas);
            
            if (datos != null) {
                dao.crear(datos);
                JOptionPane.showMessageDialog(view, "Alumno añadido correctamente");
                cargar();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error al crear: " + e.getMessage());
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
        if (alumno == null) return;

        try {
            List<EmpresaModel> empresas = empresaDao.listarEmpresas();

            AlumnoModel editado = view.mostrarFormulario(alumno, empresas);

            if (editado != null) {
                dao.actualizar(editado);
                JOptionPane.showMessageDialog(view, "Alumno Actualizado");
                cargar();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error al actualizar: " + e.getMessage());
        }
    }
}