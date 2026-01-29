package dao;

import db.Conexion;
import models.AlumnoModel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAO {

    public List<AlumnoModel> listar() throws SQLException {
        List<AlumnoModel> lista = new ArrayList<>();
        String sql = "SELECT * FROM alumnos";

        try (Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new AlumnoModel(
                        rs.getString("Matricula"),
                        rs.getString("Nombre"),
                        rs.getString("ApellidoPaterno"),
                        rs.getString("ApellidoMaterno"),
                        rs.getString("Correo"),
                        (Integer) rs.getObject("idEmpresa")));
            }
        }
        return lista;
    }

    public void eliminar(String matricula) throws SQLException {
        String sql = "DELETE FROM alumnos WHERE Matricula=?";
        try (Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, matricula);
            ps.executeUpdate();
        }
    }

    public void actualizar(AlumnoModel alumno) throws SQLException {
        String sql = "UPDATE alumnos SET Nombre=?, ApellidoPaterno=?, ApellidoMaterno=?, Correo=?, idEmpresa=? WHERE Matricula=?";
        try (Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, alumno.getNombre());
            ps.setString(2, alumno.getApellidoPaterno());
            ps.setString(3, alumno.getApellidoMaterno());
            ps.setString(4, alumno.getCorreo());
            ps.setObject(5, alumno.getIdEmpresa());
            ps.setString(6, alumno.getMatricula());
            if (alumno.getIdEmpresa() == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, alumno.getIdEmpresa());
            }

            ps.setString(6, alumno.getMatricula());
            ps.executeUpdate();
        }
    }
}