package Controlador;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Modelo.Empleado;

public class EmpleadoControlador {

    private Connection conexion;

    public EmpleadoControlador() {
        this(ConfiguracionBD.obtenerRutaBD());
    }

    public EmpleadoControlador(String rutaBaseDeDatos) {
        try {
            Class.forName("org.sqlite.JDBC");
            String ruta = ConfiguracionBD.obtenerRutaBD();
            if (ruta == null || ruta.trim().isEmpty()) {
                ruta = rutaBaseDeDatos;
            }
            if (ruta == null || ruta.trim().isEmpty()) {
                ruta = "Agencia.db";
            }

            ruta = ruta.trim().replace("\\", "/");
            if (ruta.startsWith("jdbc:sqlite:")) {
                ruta = ruta.substring("jdbc:sqlite:".length());
            } else if (ruta.startsWith("sqlite:")) {
                ruta = ruta.substring("sqlite:".length());
            }

            conexion = DriverManager.getConnection("jdbc:sqlite:" + ruta);
            asegurarColumnaSueldoFijo();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    // Agrega la columna sueldo_fijo a la tabla existente sin borrar datos
    private void asegurarColumnaSueldoFijo() {
        String sql = "ALTER TABLE empleado ADD COLUMN sueldo_fijo INTEGER DEFAULT 0";
        try (Statement stmt = conexion.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            // Si la columna ya existe, SQLite lanza una excepción que ignoramos
        }
    }

    // Crear (INSERT)
    public boolean registrarEmpleado(Empleado empleado) {
        String sql = "INSERT INTO empleado (nombre, apellido, dni, contrasena, sueldo_fijo) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, empleado.getNombre());
            stmt.setString(2, empleado.getApellido());
            stmt.setString(3, empleado.getDni());
            stmt.setString(4, empleado.getContrasena());
            stmt.setInt(5, empleado.isSueldoFijo() ? 1 : 0);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al registrar empleado: " + e.getMessage());
            return false;
        }
    }

    // Leer (SELECT) - ahora incluye el ID y sueldo_fijo
    public List<Empleado> obtenerTodosLosEmpleados() {
        List<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT * FROM empleado";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Empleado e = new Empleado(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("dni"),
                    rs.getString("contrasena"),
                    rs.getInt("sueldo_fijo") == 1
                );
                empleados.add(e);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener empleados: " + e.getMessage());
        }
        return empleados;
    }

    // Buscar por DNI
    public Empleado buscarPorDni(String dni) {
        String sql = "SELECT * FROM empleado WHERE dni = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, dni);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Empleado(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("dni"),
                    rs.getString("contrasena"),
                    rs.getInt("sueldo_fijo") == 1
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar empleado: " + e.getMessage());
        }
        return null;
    }

    public Empleado buscarPorDniYContrasenia(String dni, String contrasenia) {
        String sql = "SELECT * FROM empleado WHERE dni = ? AND contrasena = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, dni);
            stmt.setString(2, contrasenia);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Empleado empleado = new Empleado();
                empleado.setId(rs.getInt("id"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setApellido(rs.getString("apellido"));
                empleado.setDni(rs.getString("dni"));
                empleado.setContrasena(rs.getString("contrasena"));
                empleado.setSueldoFijo(rs.getInt("sueldo_fijo") == 1);
                return empleado;
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar empleado por DNI y contraseña: " + e.getMessage());
        }

        return null;
    }

    public boolean eliminarPorDni(String dni) {
        String sql = "DELETE FROM empleado WHERE dni = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, dni);
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar empleado por DNI: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizarEmpleado(Empleado empleado) {
        boolean usarId = empleado.getId() > 0;
        String sql = usarId
                ? "UPDATE empleado SET nombre = ?, apellido = ?, dni = ?, contrasena = ?, sueldo_fijo = ? WHERE id = ?"
                : "UPDATE empleado SET nombre = ?, apellido = ?, contrasena = ?, sueldo_fijo = ? WHERE dni = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            if (usarId) {
                stmt.setString(1, empleado.getNombre());
                stmt.setString(2, empleado.getApellido());
                stmt.setString(3, empleado.getDni());
                stmt.setString(4, empleado.getContrasena());
                stmt.setInt(5, empleado.isSueldoFijo() ? 1 : 0);
                stmt.setInt(6, empleado.getId());
            } else {
                stmt.setString(1, empleado.getNombre());
                stmt.setString(2, empleado.getApellido());
                stmt.setString(3, empleado.getContrasena());
                stmt.setInt(4, empleado.isSueldoFijo() ? 1 : 0);
                stmt.setString(5, empleado.getDni());
            }
            int filasActualizadas = stmt.executeUpdate();
            return filasActualizadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar empleado: " + e.getMessage());
            return false;
        }
    }

    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}