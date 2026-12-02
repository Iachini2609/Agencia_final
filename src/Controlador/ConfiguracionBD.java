package Controlador;

import java.awt.Component;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ConfiguracionBD {

	private static final String ARCHIVO_CONFIG = "config.properties";
	private static final String CLAVE_RUTA_DB = "ruta.db";
	private static final String DB_POR_DEFECTO = "Agencia.db";

	public static String obtenerRutaBD() {
		Properties props = new Properties();
		File cfg = new File(ARCHIVO_CONFIG);
		if (cfg.exists()) {
			try (FileInputStream fis = new FileInputStream(cfg)) {
				props.load(fis);
				String ruta = props.getProperty(CLAVE_RUTA_DB);
				if (ruta != null && !ruta.trim().isEmpty()) {
					return ruta.trim();
				}
			} catch (IOException ignored) {
			}
		}
		return DB_POR_DEFECTO;
	}

	public static void guardarRutaBD(String nuevaRuta) {
		Properties props = new Properties();
		File cfg = new File(ARCHIVO_CONFIG);
		if (cfg.exists()) {
			try (FileInputStream fis = new FileInputStream(cfg)) {
				props.load(fis);
			} catch (IOException ignored) {
			}
		}
		props.setProperty(CLAVE_RUTA_DB, nuevaRuta);
		try (FileOutputStream fos = new FileOutputStream(ARCHIVO_CONFIG)) {
			props.store(fos, "Configuracion de Base de Datos - Agencia");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static boolean seleccionarYCargarBaseDeDatos(Component padre) {
		JFileChooser chooser = new JFileChooser();
		chooser.setDialogTitle("Seleccionar base de datos SQLite");
		chooser.setFileFilter(new FileNameExtensionFilter("Bases de datos SQLite (*.db, *.sqlite, *.sqlite3)", "db", "sqlite", "sqlite3"));

		File actual = new File(obtenerRutaBD());
		if (actual.getParentFile() != null && actual.getParentFile().exists()) {
			chooser.setCurrentDirectory(actual.getParentFile());
		}

		int res = chooser.showOpenDialog(padre);
		if (res == JFileChooser.APPROVE_OPTION) {
			File seleccionada = chooser.getSelectedFile();
			if (!seleccionada.exists()) {
				JOptionPane.showMessageDialog(padre, "El archivo seleccionado no existe.", "Error", JOptionPane.ERROR_MESSAGE);
				return false;
			}
			guardarRutaBD(seleccionada.getAbsolutePath());
			JOptionPane.showMessageDialog(padre,
					"Base de datos configurada:\n" + seleccionada.getAbsolutePath() +
					"\n\nSe usará de ahora en adelante.",
					"Base de datos cargada", JOptionPane.INFORMATION_MESSAGE);
			return true;
		}
		return false;
	}

	public static void generarRespaldo(Component padre) {
		File origen = new File(obtenerRutaBD());
		if (!origen.exists()) {
			JOptionPane.showMessageDialog(padre,
					"No se encontró la base de datos actual en:\n" + origen.getAbsolutePath(),
					"Error al respaldar", JOptionPane.ERROR_MESSAGE);
			return;
		}

		JFileChooser chooser = new JFileChooser();
		chooser.setDialogTitle("Elegir carpeta donde guardar el respaldo");
		chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
		chooser.setAcceptAllFileFilterUsed(false);

		int res = chooser.showSaveDialog(padre);
		if (res == JFileChooser.APPROVE_OPTION) {
			File carpetaDestino = chooser.getSelectedFile();
			String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
			String nombreBase = origen.getName().replaceFirst("\\.[^.]+$", "");
			Path destino = Paths.get(carpetaDestino.getAbsolutePath(), nombreBase + "_respaldo_" + timestamp + ".db");

			try {
				Files.copy(origen.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
				JOptionPane.showMessageDialog(padre,
						"Respaldo generado correctamente en:\n" + destino.toAbsolutePath(),
						"Respaldo completado", JOptionPane.INFORMATION_MESSAGE);
			} catch (IOException e) {
				JOptionPane.showMessageDialog(padre,
						"Error al crear el respaldo:\n" + e.getMessage(),
						"Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	public static void respaldoAutomaticoDiario() {
		try {
			File origen = new File(obtenerRutaBD());
			if (!origen.exists()) {
				return;
			}

			LocalDate hoy = LocalDate.now();
			String carpetaMes = hoy.format(DateTimeFormatter.ofPattern("yyyy-MM"));
			String fechaDia = hoy.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

			File carpetaBase = origen.getParentFile() != null ? origen.getParentFile() : new File(".");
			Path dirMes = Paths.get(carpetaBase.getAbsolutePath(), "Respaldos_BD", carpetaMes);
			Files.createDirectories(dirMes);

			String nombreBase = origen.getName().replaceFirst("\\.[^.]+$", "");
			Path destino = dirMes.resolve(nombreBase + "_" + fechaDia + ".db");

			Files.copy(origen.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
		} catch (Exception e) {
			System.out.println("No se pudo realizar el respaldo automático: " + e.getMessage());
		}
	}
}