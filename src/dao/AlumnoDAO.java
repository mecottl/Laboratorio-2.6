package dao;

import db.Conexion;
import models.AlumnoModel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAO {

    public List<AlumnoModel> listar() throws SQLException {
        List<AlumnoModel> lista = new ArrayList<>();
        String sql = """
                    SELECT alumnos.*, empresas.nombre AS nombreEmpresa
                    FROM alumnos
                    LEFT JOIN empresas
                    ON alumnos.idEmpresa = empresas.idEmpresa
                """;

        try (Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                AlumnoModel alumno = new AlumnoModel(
                        rs.getString("Matricula"),
                        rs.getString("Nombre"),
                        rs.getString("ApellidoPaterno"),
                        rs.getString("ApellidoMaterno"),
                        rs.getString("Correo"),
                        (Integer) rs.getObject("idEmpresa"));

                Object idObj = rs.getObject("idEmpresa");
                if (idObj != null) {
                    alumno.setIdEmpresa((Integer) idObj);
                }
                alumno.setNombreEmpresa(rs.getString("nombreEmpresa"));

                lista.add(alumno);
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

    public void crear(AlumnoModel alumno) throws SQLException {
        String sql = "INSERT INTO alumnos (matricula, nombre, apellidoPaterno, apellidoMaterno, correo, idEmpresa) VALUES (?,?,?,?,?,?)";

        try (Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, alumno.getMatricula());
            ps.setString(2, alumno.getNombre());
            ps.setString(3, alumno.getApellidoPaterno());
            ps.setString(4, alumno.getApellidoMaterno());
            ps.setString(5, alumno.getCorreo());

            if (alumno.getIdEmpresa() == null) {
                ps.setNull(6, java.sql.Types.INTEGER);
            } else {
                ps.setInt(6, alumno.getIdEmpresa());
            }

            ps.executeUpdate();
        }
    }

}