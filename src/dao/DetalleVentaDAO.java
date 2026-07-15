package dao;

import conexion.ConexionBD;
import modelo.DetalleVenta;
import oracle.jdbc.OracleTypes;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class DetalleVentaDAO {

    public int insertar(DetalleVenta d) throws SQLException {
        String sql = "{call sp_insertar_detalle_venta(?,?,?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, d.getIdVenta());
            cs.setInt(2, d.getIdProducto());
            cs.setInt(3, d.getCantidad());
            cs.registerOutParameter(4, Types.NUMERIC);
            cs.execute();
            return cs.getInt(4);
        }
    }

    public List<DetalleVenta> listarPorVenta(int idVenta) throws SQLException {
        List<DetalleVenta> lista = new ArrayList<>();
        String sql = "{call sp_listar_detalle_venta(?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idVenta);
            cs.registerOutParameter(2, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(2)) {
                while (rs.next()) {
                    DetalleVenta d = new DetalleVenta(rs.getInt("id_detalle"), idVenta,
                            rs.getInt("id_producto"), rs.getInt("cantidad"),
                            rs.getDouble("precio_unitario"), rs.getDouble("subtotal"));
                    d.setNombreProducto(rs.getString("nombre_producto"));
                    lista.add(d);
                }
            }
        }
        return lista;
    }
}
