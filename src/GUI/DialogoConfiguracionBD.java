package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import Controlador.ConfiguracionBD;

public class DialogoConfiguracionBD extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTextArea txtRutaActual;

	public DialogoConfiguracionBD(Frame owner) {
		super(owner, "Configuración de Base de Datos", true);
		setSize(480, 310);
		setLayout(new BorderLayout());
		setResizable(false);

		JPanel header = new JPanel(new BorderLayout());
		header.setBackground(new Color(180, 0, 10));
		header.setBorder(new EmptyBorder(12, 16, 12, 16));

		JLabel lblTit = new JLabel("⚙ Configuración de Base de Datos");
		lblTit.setForeground(Color.WHITE);
		lblTit.setFont(new Font("Tahoma", Font.BOLD, 17));
		header.add(lblTit, BorderLayout.CENTER);
		add(header, BorderLayout.NORTH);

		JPanel centro = new JPanel(new BorderLayout(8, 8));
		centro.setBackground(Color.WHITE);
		centro.setBorder(new EmptyBorder(14, 16, 10, 16));

		JLabel lblActual = new JLabel("Base de datos activa:");
		lblActual.setFont(new Font("Segoe UI", Font.BOLD, 13));
		centro.add(lblActual, BorderLayout.NORTH);

		txtRutaActual = new JTextArea(ConfiguracionBD.obtenerRutaBD());
		txtRutaActual.setEditable(false);
		txtRutaActual.setLineWrap(true);
		txtRutaActual.setWrapStyleWord(true);
		txtRutaActual.setFont(new Font("Consolas", Font.PLAIN, 12));
		txtRutaActual.setBackground(new Color(245, 245, 245));
		txtRutaActual.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(new Color(200, 200, 200)),
				new EmptyBorder(8, 10, 8, 10)));
		centro.add(txtRutaActual, BorderLayout.CENTER);

		JPanel grillaBotones = new JPanel(new GridLayout(2, 2, 10, 10));
		grillaBotones.setOpaque(false);
		grillaBotones.setBorder(new EmptyBorder(10, 0, 0, 0));

		JButton btnCargar = crearBoton("Cargar Base de Datos", new Color(180, 0, 10), Color.WHITE);
		btnCargar.addActionListener(e -> {
			if (ConfiguracionBD.seleccionarYCargarBaseDeDatos(this)) {
				actualizarRuta();
			}
		});

		JButton btnRespaldo = crearBoton("Generar Respaldo", new Color(0, 135, 60), Color.WHITE);
		btnRespaldo.addActionListener(e -> ConfiguracionBD.generarRespaldo(this));

		JButton btnDefecto = crearBoton("Usar Agencia.db", new Color(235, 235, 235), Color.BLACK);
		btnDefecto.addActionListener(e -> {
			ConfiguracionBD.guardarRutaBD("Agencia.db");
			actualizarRuta();
			JOptionPane.showMessageDialog(this, "Se restableció la ruta por defecto: Agencia.db");
		});

		JButton btnCerrar = crearBoton("Cerrar", new Color(65, 68, 70), Color.WHITE);
		btnCerrar.addActionListener(e -> dispose());

		grillaBotones.add(btnCargar);
		grillaBotones.add(btnRespaldo);
		grillaBotones.add(btnDefecto);
		grillaBotones.add(btnCerrar);

		centro.add(grillaBotones, BorderLayout.SOUTH);
		add(centro, BorderLayout.CENTER);

		JPanel pie = new JPanel(new FlowLayout(FlowLayout.LEFT));
		pie.setBackground(new Color(250, 250, 250));
		pie.setBorder(new EmptyBorder(4, 16, 8, 16));
		JLabel lblNota = new JLabel("Tip: ideal tenerlo en Login para cargar la BD antes de iniciar sesión.");
		lblNota.setFont(new Font("Segoe UI", Font.ITALIC, 11));
		lblNota.setForeground(Color.DARK_GRAY);
		pie.add(lblNota);
		add(pie, BorderLayout.SOUTH);

		setLocationRelativeTo(owner);
	}

	private void actualizarRuta() {
		txtRutaActual.setText(ConfiguracionBD.obtenerRutaBD());
	}

	private JButton crearBoton(String texto, Color bg, Color fg) {
		JButton btn = new JButton(texto);
		btn.setFont(new Font("Tahoma", Font.BOLD, 13));
		btn.setBackground(bg);
		btn.setForeground(fg);
		btn.setFocusPainted(false);
		btn.setPreferredSize(new Dimension(180, 36));
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		return btn;
	}
}