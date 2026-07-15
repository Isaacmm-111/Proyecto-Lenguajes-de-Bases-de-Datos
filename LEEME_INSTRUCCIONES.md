# Instrucciones para abrir el proyecto en Apache NetBeans

## 1. Requisitos previos
- Apache NetBeans (con soporte para proyectos Java Ant "Java Application").
- JDK 17 o superior instalado.
- Oracle Database (XE o similar) con el esquema del proyecto ya creado
  (ver carpeta `sql/`, archivo `00_ejecutar_todo.sql`).
- Driver JDBC de Oracle: **ojdbc8.jar** (descargar desde el sitio oficial de
  Oracle o desde el instalador de Oracle Database / SQL Developer).

## 2. Pasos para abrir el proyecto
1. Copiar el archivo `ojdbc8.jar` dentro de la carpeta `lib/` de este proyecto
   (`Super24HorasApp/lib/ojdbc8.jar`).
2. Abrir NetBeans → **Archivo → Abrir Proyecto...** → seleccionar la carpeta
   `Super24HorasApp` (esta carpeta, la que contiene `build.xml`).
3. La primera vez que se abra, NetBeans regenerará automáticamente el archivo
   `nbproject/build-impl.xml`. Esto es normal.
4. Verificar que la librería `ojdbc8.jar` quede referenciada en
   **Propiedades del proyecto → Libraries** (ya está declarada en
   `nbproject/project.properties`, pero si NetBeans no la detecta, agregarla
   manualmente con "Add JAR/Folder").

## 3. Configurar la conexión a la base de datos
Editar la clase `conexion/ConexionBD.java` y ajustar las constantes según su
entorno local:

```java
private static final String URL  = "jdbc:oracle:thin:@localhost:1521:xe";
private static final String USER = "super24horas";
private static final String PASSWORD = "super24horas";
```

## 4. Ejecutar el script de base de datos
Antes de correr la aplicación Java, ejecutar en SQL Developer (conectado al
usuario/esquema del proyecto) el script `sql/00_ejecutar_todo.sql`, el cual
crea tablas, secuencias, triggers, vistas, funciones, procedimientos y
paquetes, además de insertar datos de prueba.

## 5. Ejecutar la aplicación
- Click derecho sobre el proyecto → **Run** (o F6).
- La clase principal es `main.Main`, que despliega un menú de consola para
  probar el CRUD de cada tabla (Categorías, Productos, Usuarios, Métodos de
  Pago y Ventas con su detalle).

## 6. Estructura de paquetes
```
src/
 ├─ conexion/   -> Conexión JDBC (ConexionBD.java)
 ├─ modelo/     -> Clases POJO (Categoria, Producto, Usuario, MetodoPago,
 │                 Venta, DetalleVenta)
 ├─ dao/        -> Acceso a datos: TODAS las operaciones se ejecutan mediante
 │                 CallableStatement invocando procedimientos, funciones y
 │                 paquetes PL/SQL (nunca SELECT/INSERT/UPDATE/DELETE directos)
 └─ main/       -> Clase Main con el menú de consola
```

## 7. Nota sobre GitHub
Subir este proyecto (código Java + carpeta `sql/`) a un repositorio de
GitHub y agregar al docente como colaborador, realizando commits periódicos
por cada integrante del grupo para que el aporte de cada persona sea
verificable durante las semanas de trabajo, tal como lo solicita la consigna.
