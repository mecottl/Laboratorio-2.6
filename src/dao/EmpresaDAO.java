package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import models.EmpresaModel;

public class EmpresaDAO {
    public List<EmpresaModel> listarEmpresas() throws SQLException {
        List<EmpresaModel> empresas = new ArrayList<>();
        String sql = "SELECT idEmpresa, nombre FROM empresas";
        try (Connection con = Conexion.getConexion();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                empresas.add(new EmpresaModel(rs.getInt("idEmpresa"), rs.getString("nombre")));
            }
        }
        return empresas;
    }
}
