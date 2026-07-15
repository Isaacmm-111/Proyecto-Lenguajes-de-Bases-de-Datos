package dao;

import conexion.ConexionBD;
import modelo.MetodoPago;
import oracle.jdbc.OracleTypes;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class MetodoPagoDAO {

    public int insertar(MetodoPago m) throws SQLException {
        String sql = "{call sp_insertar_metodo_pago(?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, m.getNombreMetodo());
            cs.registerOutParameter(2, Types.NUMERIC);
            cs.execute();
            return cs.getInt(2);
        }
    }

    public List<MetodoPago> listarTodos() throws SQLException {
        List<MetodoPago> lista = new ArrayList<>();
        String sql = "{call sp_listar_metodos_pago(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {
                while (rs.next()) {
                    lista.add(new MetodoPago(rs.getInt("id_metodo_pago"), rs.getString("nombre_metodo")));
                }
            }
        }
        return lista;
    }

    public void actualizar(MetodoPago m) throws SQLException {
        String sql = "{call sp_actualizar_metodo_pago(?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, m.getIdMetodoPago());
            cs.setString(2, m.getNombreMetodo());
            cs.execute();
        }
    }

    public void eliminar(int idMetodoPago) throws SQLException {
        String sql = "{call sp_eliminar_metodo_pago(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idMetodoPago);
            cs.execute();
        }
    }
}
