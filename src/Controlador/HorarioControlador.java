package Controlador;

import Modelo.Horarios;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class HorarioControlador {

    private Connection conexion;

    public HorarioControlador() {
        try {
            Class.forName("org.sqlite.JDBC");
            conexion = DriverManager.getConnection(obtenerUrlSqlite());
            asegurarColumnaObservaciones();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    private String obtenerUrlSqlite() {
        String ruta = ConfiguracionBD.obtenerRutaBD();
        if (ruta == null || ruta.trim().isEmpty()) {
            ruta = "Agencia.db";
        }
        ruta = ruta.trim().replace("\\", "/");
        if (ruta.startsWith("jdbc:sqlite:")) {
            return ruta;
        }
        if (ruta.startsWith("sqlite:")) {
            ruta = ruta.substring("sqlite:".length());
        }
        return "jdbc:sqlite:" + ruta;
    }

    private void asegurarColumnaObservaciones() {
        String sql = "ALTER TABLE horarios ADD COLUMN observaciones TEXT DEFAULT ''";
        try (Statement stmt = conexion.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            // La columna ya existe
        }
    }

    // Insertar horario completo (usado para carga manual)
    public boolean registrarHorario(Horarios horario) {
        String sql = "INSERT INTO horarios (empleado_id, fecha, turno, hora_entrada, hora_salida, feriado, observaciones) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, horario.getEmpleadoId());
            stmt.setString(2, horario.getFecha().toString());
            stmt.setString(3, horario.getTurno());
            stmt.setString(4, horario.getHoraEntrada() != null ? horario.getHoraEntrada().toString() : "");
            stmt.setString(5, horario.getHoraSalida() != null ? horario.getHoraSalida().toString() : null);
            stmt.setBoolean(6, horario.isFeriado());
            stmt.setString(7, horario.getObservaciones());

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al registrar horario: " + e.getMessage());
            return false;
        }
    }

    public boolean registrarEntrada(int empleadoId, String fecha, String turno, String horaEntrada) {
        return registrarEntrada(empleadoId, fecha, turno, horaEntrada, "");
    }

    public boolean registrarEntrada(int empleadoId, String fecha, String turno, String horaEntrada, String observaciones) {
        String sql = "INSERT INTO horarios (empleado_id, fecha, turno, hora_entrada, feriado, observaciones) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, empleadoId);
            stmt.setString(2, fecha);
            stmt.setString(3, turno);
            stmt.setString(4, horaEntrada);
            stmt.setBoolean(5, false);
            stmt.setString(6, observaciones != null ? observaciones : "");

            int filas = stmt.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean yaTieneEntrada(int empleadoId, String fecha, String turno) {
        String sql = "SELECT COUNT(*) FROM horarios WHERE empleado_id = ? AND fecha = ? AND turno = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, empleadoId);
            stmt.setString(2, fecha);
            stmt.setString(3, turno);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar entrada existente: " + e.getMessage());
        }
        return false;
    }

    public boolean yaTieneSalida(int empleadoId, String fecha, String turno) {
        String sql = "SELECT hora_salida FROM horarios WHERE empleado_id = ? AND fecha = ? AND turno = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, empleadoId);
            stmt.setString(2, fecha);
            stmt.setString(3, turno);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String horaSalida = rs.getString("hora_salida");
                return horaSalida != null && !horaSalida.isEmpty();
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar salida existente: " + e.getMessage());
        }
        return false;
    }

    public boolean tieneEntradaSinSalida(int empleadoId, String fecha, String turno) {
        String sql = "SELECT hora_entrada, hora_salida FROM horarios WHERE empleado_id = ? AND fecha = ? AND turno = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, empleadoId);
            stmt.setString(2, fecha);
            stmt.setString(3, turno);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String entrada = rs.getString("hora_entrada");
                String salida = rs.getString("hora_salida");
                return (entrada != null && !entrada.isEmpty()) && (salida == null || salida.isEmpty());
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar entrada sin salida: " + e.getMessage());
        }
        return false;
    }

    public void actualizarHorario(int horarioId, String fecha, String turno, String entrada, String salida, boolean feriado, String observaciones) {
        String sql = "UPDATE horarios SET fecha = ?, turno = ?, hora_entrada = ?, hora_salida = ?, feriado = ?, observaciones = ? WHERE id = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, fecha);
            stmt.setString(2, turno);
            stmt.setString(3, (entrada != null && !entrada.isEmpty()) ? entrada : "");
            stmt.setString(4, (salida != null && !salida.isEmpty()) ? salida : null);
            stmt.setBoolean(5, feriado);
            stmt.setString(6, observaciones != null ? observaciones : "");
            stmt.setInt(7, horarioId);

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean registrarSalida(int empleadoId, LocalDate fecha, String turno, LocalTime horaSalida) {
        return registrarSalida(empleadoId, fecha, turno, horaSalida, "");
    }

    public boolean registrarSalida(int empleadoId, LocalDate fecha, String turno, LocalTime horaSalida, String nuevaObs) {
        String obsFinal = nuevaObs != null ? nuevaObs.trim() : "";

        // Si ya había una observación en la entrada, la conservamos
        if (!obsFinal.isEmpty()) {
            String sqlGet = "SELECT observaciones FROM horarios WHERE empleado_id = ? AND fecha = ? AND turno = ?";
            try (PreparedStatement psGet = conexion.prepareStatement(sqlGet)) {
                psGet.setInt(1, empleadoId);
                psGet.setString(2, fecha.toString());
                psGet.setString(3, turno);
                ResultSet rs = psGet.executeQuery();
                if (rs.next()) {
                    String obsActual = rs.getString("observaciones");
                    if (obsActual != null && !obsActual.trim().isEmpty()) {
                        obsFinal = obsActual.trim() + " | " + obsFinal;
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

            String sql = "UPDATE horarios SET hora_salida = ?, observaciones = ? WHERE empleado_id = ? AND fecha = ? AND turno = ?";
            try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
                stmt.setString(1, horaSalida.toString());
                stmt.setString(2, obsFinal);
                stmt.setInt(3, empleadoId);
                stmt.setString(4, fecha.toString());
                stmt.setString(5, turno);
                return stmt.executeUpdate() > 0;
            } catch (SQLException e) {
                System.out.println("Error al registrar salida: " + e.getMessage());
                return false;
            }
        } else {
            String sql = "UPDATE horarios SET hora_salida = ? WHERE empleado_id = ? AND fecha = ? AND turno = ?";
            try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
                stmt.setString(1, horaSalida.toString());
                stmt.setInt(2, empleadoId);
                stmt.setString(3, fecha.toString());
                stmt.setString(4, turno);
                return stmt.executeUpdate() > 0;
            } catch (SQLException e) {
                System.out.println("Error al registrar salida: " + e.getMessage());
                return false;
            }
        }
    }

    public List<Horarios> obtenerHorariosPorEmpleadoYMes(int empleadoId, int mes, int anio) {
        return obtenerHorariosPorMes(empleadoId, mes, anio);
    }

    public boolean actualizarFeriado(int horarioId, boolean feriado) {
        String sql = "UPDATE horarios SET feriado = ? WHERE id = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setBoolean(1, feriado);
            stmt.setInt(2, horarioId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizarObservacion(int horarioId, String observacion) {
        String sql = "UPDATE horarios SET observaciones = ? WHERE id = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, observacion != null ? observacion.trim() : "");
            stmt.setInt(2, horarioId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Horarios> obtenerHorariosPorMes(int empleadoId, int mes, int anio) {
        List<Horarios> listaHorarios = new ArrayList<>();
        String sql = "SELECT * FROM horarios WHERE empleado_id = ? AND strftime('%m', fecha) = ? AND strftime('%Y', fecha) = ? ORDER BY fecha ASC";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, empleadoId);
            stmt.setString(2, String.format("%02d", mes));
            stmt.setString(3, String.valueOf(anio));

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Horarios h = new Horarios();
                h.setId(rs.getInt("id"));
                h.setEmpleadoId(rs.getInt("empleado_id"));
                h.setFecha(LocalDate.parse(rs.getString("fecha"), DateTimeFormatter.ISO_LOCAL_DATE));
                h.setTurno(rs.getString("turno"));

                String horaEntradaStr = rs.getString("hora_entrada");
                if (horaEntradaStr != null && !horaEntradaStr.trim().isEmpty()) {
                    h.setHoraEntrada(LocalTime.parse(horaEntradaStr, DateTimeFormatter.ISO_LOCAL_TIME));
                }

                String horaSalidaStr = rs.getString("hora_salida");
                if (horaSalidaStr != null && !horaSalidaStr.trim().isEmpty()) {
                    h.setHoraSalida(LocalTime.parse(horaSalidaStr, DateTimeFormatter.ISO_LOCAL_TIME));
                }

                h.setFeriado(rs.getBoolean("feriado"));
                String obs = rs.getString("observaciones");
                h.setObservaciones(obs != null ? obs : "");

                listaHorarios.add(h);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("Error al obtener horarios: " + e.getMessage());
        }
        return listaHorarios;
    }

    public double calcularHorasTrabajadas(int empleadoId, int mes, int anio) {
        double totalHoras = 0;
        List<Horarios> horarios = obtenerHorariosPorMes(empleadoId, mes, anio);
        for (Horarios h : horarios) {
            if (h.getHoraEntrada() != null && h.getHoraSalida() != null) {
                long minutos = java.time.Duration.between(h.getHoraEntrada(), h.getHoraSalida()).toMinutes();
                totalHoras += minutos / 60.0;
            }
        }
        return totalHoras;
    }

    public double calcularSueldo(int empleadoId, int mes, int anio, double valorHora) {
        return calcularHorasTrabajadas(empleadoId, mes, anio) * valorHora;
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

    public double calcularAguinaldo(int empleadoId, int anio, double valorHora) {
        double mejorSueldo = 0.0;
        for (int mes = 1; mes <= 6; mes++) {
            double sueldoMes = calcularSueldo(empleadoId, mes, anio, valorHora);
            if (sueldoMes > mejorSueldo) {
                mejorSueldo = sueldoMes;
            }
        }
        return mejorSueldo / 2.0;
    }

    public LocalTime obtenerHoraEntrada(int empleadoId, String fecha, String turno) {
        String sql = "SELECT hora_entrada FROM horarios WHERE empleado_id = ? AND fecha = ? AND turno = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, empleadoId);
            stmt.setString(2, fecha);
            stmt.setString(3, turno);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String entrada = rs.getString("hora_entrada");
                if (entrada != null && !entrada.trim().isEmpty()) {
                    return LocalTime.parse(entrada, DateTimeFormatter.ISO_LOCAL_TIME);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener hora de entrada: " + e.getMessage());
        }
        return null;
    }
}