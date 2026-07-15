package dao;

import conexion.ConexionBD;
import modelo.Venta;
import oracle.jdbc.OracleTypes;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    public int insertar(Venta v) throws SQLException {
        String sql = "{call sp_insertar_venta(?,?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, v.getIdUsuario());
            cs.setInt(2, v.getIdMetodoPago());
            cs.registerOutParameter(3, Types.NUMERIC);
            cs.execute();
            return cs.getInt(3);
        }
    }

    public List<Venta> listarTodas() throws SQLException {
        List<Venta> lista = new ArrayList<>();
        String sql = "{call sp_listar_ventas(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {
                while (rs.next()) {
                    lista.add(new Venta(rs.getInt("id_venta"), rs.getTimestamp("fecha_venta"),
                            rs.getInt("id_usuario"), rs.getInt("id_metodo_pago"),
                            rs.getDouble("total_venta")));
                }
            }
        }
        return lista;
    }

    public void actualizar(int idVenta, int idMetodoPago) throws SQLException {
        String sql = "{call sp_actualizar_venta(?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idVenta);
            cs.setInt(2, idMetodoPago);
            cs.execute();
        }
    }

    public void eliminar(int idVenta) throws SQLException {
        String sql = "{call sp_eliminar_venta(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idVenta);
            cs.execute();
        }
    }

    /** Anula una venta completa (repone stock) usando el paquete PKG_VENTA. */
    public void anularVenta(int idVenta) throws SQLException {
        String sql = "{call pkg_venta.anular_venta(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idVenta);
            cs.execute();
        }
    }
}
