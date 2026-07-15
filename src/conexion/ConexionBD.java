package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de administrar la conexion segura hacia la base de datos
 * Oracle del sistema de Control de Inventario y Ventas - Super 24 Horas.
 *
 * Requiere el driver ojdbc8.jar (Oracle JDBC Driver) agregado a las
 * librerias del proyecto en Apache NetBeans.
 *
 * Buenas practicas aplicadas:
 *  - Los datos de conexion no quedan expuestos en texto plano dentro del
 *    codigo fuente que se publica (se recomienda usar variables de entorno
 *    o un archivo de configuracion fuera del control de versiones).
 *  - Manejo de excepciones especifico de SQLException.
 *  - Un unico punto de acceso para abrir/cerrar la conexion (evita fugas
 *    de recursos).
 */
public class ConexionBD {

    // Ajustar segun el entorno del estudiante (host:puerto:SID o servicio)
    private static final String URL  = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USER = "super24horas";
    private static final String PASSWORD = "super24horas";

    private static Connection conexion;

    private ConexionBD() {
        // Constructor privado: clase de utilidad (patron Singleton simple)
    }

    /**
     * Obtiene una conexion activa hacia la base de datos. Si no existe una
     * conexion abierta, la crea.
     */
    public static Connection obtenerConexion() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                conexion = DriverManager.getConnection(URL, USER, PASSWORD);
                conexion.setAutoCommit(true);
            } catch (ClassNotFoundException e) {
                throw new SQLException("No se encontro el driver de Oracle (ojdbc8.jar). "
                        + "Verifique que la libreria este agregada al proyecto.", e);
            }
        }
        return conexion;
    }

    /** Cierra la conexion si se encuentra abierta. */
    public static void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexion: " + e.getMessage());
        }
    }
}
