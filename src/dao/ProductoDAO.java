package dao;

import conexion.ConexionBD;
import modelo.Producto;
import oracle.jdbc.OracleTypes;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public int insertar(Producto p) throws SQLException {
        String sql = "{call sp_insertar_producto(?,?,?,?,?,?,?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, p.getNombreProducto());
            cs.setString(2, p.getDescripcion());
            cs.setDouble(3, p.getPrecioVenta());
            cs.setString(4, p.getUnidadMedida());
            cs.setInt(5, p.getStockActual());
            cs.setInt(6, p.getStockMinimo());
            cs.setInt(7, p.getIdCategoria());
            cs.registerOutParameter(8, Types.NUMERIC);
            cs.execute();
            return cs.getInt(8);
        }
    }

    public Producto consultarPorId(int idProducto) throws SQLException {
        String sql = "{call sp_consultar_producto(?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idProducto);
            cs.registerOutParameter(2, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(2)) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        }
        return null;
    }

    public List<Producto> listarTodos() throws SQLException {
        List<Producto> lista = new ArrayList<>();
        String sql = "{call sp_listar_productos(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }
        return lista;
    }

    public void actualizar(Producto p) throws SQLException {
        String sql = "{call sp_actualizar_producto(?,?,?,?,?,?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, p.getIdProducto());
            cs.setString(2, p.getNombreProducto());
            cs.setString(3, p.getDescripcion());
            cs.setDouble(4, p.getPrecioVenta());
            cs.setString(5, p.getUnidadMedida());
            cs.setInt(6, p.getStockMinimo());
            cs.setInt(7, p.getIdCategoria());
            cs.execute();
        }
    }

    public void eliminar(int idProducto) throws SQLException {
        String sql = "{call sp_eliminar_producto(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idProducto);
            cs.execute();
        }
    }

    private Producto mapear(ResultSet rs) throws SQLException {
        return new Producto(
                rs.getInt("id_producto"),
                rs.getString("nombre_producto"),
                rs.getString("descripcion"),
                rs.getDouble("precio_venta"),
                rs.getString("unidad_medida"),
                rs.getInt("stock_actual"),
                rs.getInt("stock_minimo"),
                rs.getInt("id_categoria"));
    }
}
