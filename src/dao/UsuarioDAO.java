package dao;

import conexion.ConexionBD;
import modelo.Usuario;
import oracle.jdbc.OracleTypes;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public int insertar(Usuario u) throws SQLException {
        String sql = "{call sp_insertar_usuario(?,?,?,?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, u.getNombreUsuario());
            cs.setString(2, u.getUsuario());
            cs.setString(3, u.getContrasena());
            cs.setString(4, u.getRol());
            cs.registerOutParameter(5, Types.NUMERIC);
            cs.execute();
            return cs.getInt(5);
        }
    }

    public Usuario consultarPorId(int idUsuario) throws SQLException {
        String sql = "{call sp_consultar_usuario(?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idUsuario);
            cs.registerOutParameter(2, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(2)) {
                if (rs.next()) {
                    return new Usuario(rs.getInt("id_usuario"), rs.getString("nombre_usuario"),
                            rs.getString("usuario"), rs.getString("rol"));
                }
            }
        }
        return null;
    }

    public List<Usuario> listarTodos() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "{call sp_listar_usuarios(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.registerOutParameter(1, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(1)) {
                while (rs.next()) {
                    lista.add(new Usuario(rs.getInt("id_usuario"), rs.getString("nombre_usuario"),
                            rs.getString("usuario"), rs.getString("rol")));
                }
            }
        }
        return lista;
    }

    public void actualizar(Usuario u) throws SQLException {
        String sql = "{call sp_actualizar_usuario(?,?,?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, u.getIdUsuario());
            cs.setString(2, u.getNombreUsuario());
            cs.setString(3, u.getUsuario());
            cs.setString(4, u.getRol());
            cs.execute();
        }
    }

    public void eliminar(int idUsuario) throws SQLException {
        String sql = "{call sp_eliminar_usuario(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idUsuario);
            cs.execute();
        }
    }

    /** Autentica un usuario y retorna su rol usando la funcion fn_validar_login. */
    public String autenticar(String usuario, String contrasena) throws SQLException {
        String sql = "{? = call fn_validar_login(?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.registerOutParameter(1, Types.VARCHAR);
            cs.setString(2, usuario);
            cs.setString(3, contrasena);
            cs.execute();
            return cs.getString(1);
        }
    }
}
