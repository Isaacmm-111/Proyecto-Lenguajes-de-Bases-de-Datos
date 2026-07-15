package dao;

import conexion.ConexionBD;
import modelo.Categoria;
import oracle.jdbc.OracleTypes;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de Categoria. Todas las operaciones se ejecutan EXCLUSIVAMENTE por
 * medio de procedimientos almacenados (CallableStatement). No se realizan
 * consultas SQL directas embebidas en el codigo Java.
 */
public class CategoriaDAO {

    public int insertar(Categoria c) throws SQLException {
        String sql = "{call sp_insertar_categoria(?,?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, c.getNombreCategoria());
            cs.setString(2, c.getDescripcion());
            cs.registerOutParameter(3, Types.NUMERIC);
            cs.execute();
            return cs.getInt(3);
        }
    }

    public Categoria consultarPorId(int idCategoria) throws SQLException {
        String sql = "{call sp_consultar_categoria(?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idCategoria);
            cs.registerOutParameter(2, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(2)) {
                if (rs.next()) {
                    return new Categoria(rs.getInt("id_categoria"),
                            rs.getString("nombre_categoria"), rs.getString("descripcion"));
                }
            }
        }
        return null;
    }

    public List<Categoria> listarTodas() throws SQLException {
        List<Categoria> lista = new ArrayList<>();
        String sql = "{call sp_listar_categorias(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {
                while (rs.next()) {
                    lista.add(new Categoria(rs.getInt("id_categoria"),
                            rs.getString("nombre_categoria"), rs.getString("descripcion")));
                }
            }
        }
        return lista;
    }

    public void actualizar(Categoria c) throws SQLException {
        String sql = "{call sp_actualizar_categoria(?,?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, c.getIdCategoria());
            cs.setString(2, c.getNombreCategoria());
            cs.setString(3, c.getDescripcion());
            cs.execute();
        }
    }

    public void eliminar(int idCategoria) throws SQLException {
        String sql = "{call sp_eliminar_categoria(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idCategoria);
            cs.execute();
        }
    }
}
