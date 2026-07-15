package main;

import conexion.ConexionBD;
import dao.CategoriaDAO;
import dao.DetalleVentaDAO;
import dao.MetodoPagoDAO;
import dao.ProductoDAO;
import dao.UsuarioDAO;
import dao.VentaDAO;
import modelo.Categoria;
import modelo.DetalleVenta;
import modelo.MetodoPago;
import modelo.Producto;
import modelo.Usuario;
import modelo.Venta;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal del proyecto. Presenta un menu de consola para probar
 * las operaciones CRUD de cada tabla del modelo relacional, todas ellas
 * ejecutadas por medio de procedimientos almacenados, funciones y
 * paquetes PL/SQL (ninguna consulta SQL se escribe directamente en Java).
 *
 * Proyecto: Sistema de Control de Inventario y Ventas - Super 24 Horas
 * Entorno de desarrollo: Apache NetBeans
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final CategoriaDAO categoriaDAO = new CategoriaDAO();
    private static final ProductoDAO productoDAO = new ProductoDAO();
    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private static final MetodoPagoDAO metodoPagoDAO = new MetodoPagoDAO();
    private static final VentaDAO ventaDAO = new VentaDAO();
    private static final DetalleVentaDAO detalleVentaDAO = new DetalleVentaDAO();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            try {
                switch (opcion) {
                    case 1 -> menuCategorias();
                    case 2 -> menuProductos();
                    case 3 -> menuUsuarios();
                    case 4 -> menuMetodosPago();
                    case 5 -> menuVentas();
                    case 0 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opcion invalida.");
                }
            } catch (SQLException e) {
                System.out.println("Error de base de datos: " + e.getMessage());
            }
        } while (opcion != 0);

        ConexionBD.cerrarConexion();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== SUPER 24 HORAS - CONTROL DE INVENTARIO Y VENTAS =====");
        System.out.println("1. Gestionar Categorias");
        System.out.println("2. Gestionar Productos");
        System.out.println("3. Gestionar Usuarios");
        System.out.println("4. Gestionar Metodos de Pago");
        System.out.println("5. Registrar / Consultar Ventas");
        System.out.println("0. Salir");
    }

    // ------------------------------- CATEGORIAS -------------------------------
    private static void menuCategorias() throws SQLException {
        System.out.println("\n-- CATEGORIAS --");
        System.out.println("1. Insertar  2. Listar  3. Actualizar  4. Eliminar");
        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1 -> {
                String nombre = leerTexto("Nombre: ");
                String desc = leerTexto("Descripcion: ");
                int id = categoriaDAO.insertar(new Categoria(0, nombre, desc));
                System.out.println("Categoria creada con id: " + id);
            }
            case 2 -> {
                List<Categoria> lista = categoriaDAO.listarTodas();
                lista.forEach(System.out::println);
            }
            case 3 -> {
                int id = leerEntero("Id categoria: ");
                String nombre = leerTexto("Nuevo nombre: ");
                String desc = leerTexto("Nueva descripcion: ");
                categoriaDAO.actualizar(new Categoria(id, nombre, desc));
                System.out.println("Categoria actualizada.");
            }
            case 4 -> {
                int id = leerEntero("Id categoria a eliminar: ");
                categoriaDAO.eliminar(id);
                System.out.println("Categoria eliminada.");
            }
            default -> System.out.println("Opcion invalida.");
        }
    }

    // ------------------------------- PRODUCTOS --------------------------------
    private static void menuProductos() throws SQLException {
        System.out.println("\n-- PRODUCTOS --");
        System.out.println("1. Insertar  2. Listar  3. Actualizar  4. Eliminar");
        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1 -> {
                String nombre = leerTexto("Nombre: ");
                String desc = leerTexto("Descripcion: ");
                double precio = leerDouble("Precio de venta: ");
                String unidad = leerTexto("Unidad de medida: ");
                int stockActual = leerEntero("Stock inicial: ");
                int stockMinimo = leerEntero("Stock minimo: ");
                int idCategoria = leerEntero("Id categoria: ");
                Producto p = new Producto(0, nombre, desc, precio, unidad, stockActual, stockMinimo, idCategoria);
                int id = productoDAO.insertar(p);
                System.out.println("Producto creado con id: " + id);
            }
            case 2 -> productoDAO.listarTodos().forEach(System.out::println);
            case 3 -> {
                int id = leerEntero("Id producto: ");
                String nombre = leerTexto("Nuevo nombre: ");
                String desc = leerTexto("Nueva descripcion: ");
                double precio = leerDouble("Nuevo precio: ");
                String unidad = leerTexto("Nueva unidad: ");
                int stockMinimo = leerEntero("Nuevo stock minimo: ");
                int idCategoria = leerEntero("Id categoria: ");
                Producto p = new Producto(id, nombre, desc, precio, unidad, 0, stockMinimo, idCategoria);
                productoDAO.actualizar(p);
                System.out.println("Producto actualizado.");
            }
            case 4 -> {
                int id = leerEntero("Id producto a eliminar: ");
                productoDAO.eliminar(id);
                System.out.println("Producto eliminado.");
            }
            default -> System.out.println("Opcion invalida.");
        }
    }

    // -------------------------------- USUARIOS ---------------------------------
    private static void menuUsuarios() throws SQLException {
        System.out.println("\n-- USUARIOS --");
        System.out.println("1. Insertar  2. Listar  3. Actualizar  4. Eliminar  5. Validar login");
        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1 -> {
                String nombre = leerTexto("Nombre completo: ");
                String usuario = leerTexto("Usuario: ");
                String contrasena = leerTexto("Contrasena: ");
                String rol = leerTexto("Rol (ADMINISTRADOR/CAJERO): ");
                Usuario u = new Usuario(0, nombre, usuario, rol);
                u.setContrasena(contrasena);
                int id = usuarioDAO.insertar(u);
                System.out.println("Usuario creado con id: " + id);
            }
            case 2 -> usuarioDAO.listarTodos().forEach(System.out::println);
            case 3 -> {
                int id = leerEntero("Id usuario: ");
                String nombre = leerTexto("Nuevo nombre: ");
                String usuario = leerTexto("Nuevo usuario: ");
                String rol = leerTexto("Nuevo rol: ");
                usuarioDAO.actualizar(new Usuario(id, nombre, usuario, rol));
                System.out.println("Usuario actualizado.");
            }
            case 4 -> {
                int id = leerEntero("Id usuario a eliminar: ");
                usuarioDAO.eliminar(id);
                System.out.println("Usuario eliminado.");
            }
            case 5 -> {
                String usuario = leerTexto("Usuario: ");
                String contrasena = leerTexto("Contrasena: ");
                String resultado = usuarioDAO.autenticar(usuario, contrasena);
                System.out.println("Resultado: " + resultado);
            }
            default -> System.out.println("Opcion invalida.");
        }
    }

    // ------------------------------ METODOS DE PAGO -----------------------------
    private static void menuMetodosPago() throws SQLException {
        System.out.println("\n-- METODOS DE PAGO --");
        System.out.println("1. Insertar  2. Listar  3. Actualizar  4. Eliminar");
        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1 -> {
                String nombre = leerTexto("Nombre del metodo: ");
                int id = metodoPagoDAO.insertar(new MetodoPago(0, nombre));
                System.out.println("Metodo de pago creado con id: " + id);
            }
            case 2 -> metodoPagoDAO.listarTodos().forEach(System.out::println);
            case 3 -> {
                int id = leerEntero("Id metodo de pago: ");
                String nombre = leerTexto("Nuevo nombre: ");
                metodoPagoDAO.actualizar(new MetodoPago(id, nombre));
                System.out.println("Metodo de pago actualizado.");
            }
            case 4 -> {
                int id = leerEntero("Id metodo de pago a eliminar: ");
                metodoPagoDAO.eliminar(id);
                System.out.println("Metodo de pago eliminado.");
            }
            default -> System.out.println("Opcion invalida.");
        }
    }

    // ---------------------------------- VENTAS -----------------------------------
    private static void menuVentas() throws SQLException {
        System.out.println("\n-- VENTAS --");
        System.out.println("1. Registrar venta (encabezado + detalle)  2. Listar ventas  "
                + "3. Ver detalle de una venta  4. Anular venta");
        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1 -> {
                int idUsuario = leerEntero("Id usuario (cajero): ");
                int idMetodoPago = leerEntero("Id metodo de pago: ");
                Venta v = new Venta();
                v.setIdUsuario(idUsuario);
                v.setIdMetodoPago(idMetodoPago);
                int idVenta = ventaDAO.insertar(v);
                System.out.println("Venta creada con id: " + idVenta);

                String continuar;
                do {
                    int idProducto = leerEntero("Id producto a agregar: ");
                    int cantidad = leerEntero("Cantidad: ");
                    DetalleVenta d = new DetalleVenta();
                    d.setIdVenta(idVenta);
                    d.setIdProducto(idProducto);
                    d.setCantidad(cantidad);
                    try {
                        detalleVentaDAO.insertar(d);
                        System.out.println("Producto agregado a la venta.");
                    } catch (SQLException e) {
                        System.out.println("No se pudo agregar el producto: " + e.getMessage());
                    }
                    continuar = leerTexto("¿Agregar otro producto? (s/n): ");
                } while (continuar.equalsIgnoreCase("s"));
            }
            case 2 -> ventaDAO.listarTodas().forEach(System.out::println);
            case 3 -> {
                int idVenta = leerEntero("Id venta: ");
                detalleVentaDAO.listarPorVenta(idVenta).forEach(System.out::println);
            }
            case 4 -> {
                int idVenta = leerEntero("Id venta a anular: ");
                ventaDAO.anularVenta(idVenta);
                System.out.println("Venta anulada y stock repuesto.");
            }
            default -> System.out.println("Opcion invalida.");
        }
    }

    // ------------------------------- UTILIDADES DE ENTRADA -----------------------
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un numero valido: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }

    private static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextDouble()) {
            System.out.print("Ingrese un numero valido: ");
            sc.next();
        }
        double valor = sc.nextDouble();
        sc.nextLine();
        return valor;
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }
}
