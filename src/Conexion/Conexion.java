package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import Controlador.ConfiguracionBD;

public class Conexion {
	Connection cx = null;

	public Connection conectar() {
		try {
			Class.forName("org.sqlite.JDBC");
			String rutaBD = ConfiguracionBD.obtenerRutaBD().replace("\\", "/");
			if (rutaBD.startsWith("sqlite:")) {
				rutaBD = rutaBD.substring("sqlite:".length());
			}
			cx = DriverManager.getConnection("jdbc:sqlite:" + rutaBD);
			System.out.println("Conectado correctamente a: " + rutaBD);
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return cx;
	}

	public void Desconectar() {
		try {
			if (cx != null && !cx.isClosed()) {
				cx.close();
				System.out.println("Desconexión exitosa");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}