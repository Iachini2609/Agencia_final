package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import Controlador.EmpleadoControlador;
import Modelo.Empleado;

public class RegistrarEmpleado extends PanelFondoPatron {

	private static final long serialVersionUID = 1L;
	private static final int TAMANO_LOGO = 450;

	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtDni;
	private JPasswordField txtContrasena;
	private JPasswordField txtRepetirContrasena;
	private JCheckBox chkSueldoFijo;

	public RegistrarEmpleado() {
		setLayout(new BorderLayout(20, 10));
		setBorder(new EmptyBorder(25, 45, 35, 45));

		// ================== TÍTULO SUPERIOR ==================
		JLabel lblRegistrarEmpleado = new JLabelConContorno("Registrar Empleado");
		lblRegistrarEmpleado.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegistrarEmpleado.setForeground(Color.WHITE);
		lblRegistrarEmpleado.setFont(new Font("Tahoma", Font.BOLD, 38));
		add(lblRegistrarEmpleado, BorderLayout.NORTH);

		// ================== CONTENIDO CENTRAL ==================
		JPanel panelCentro = new JPanel(new GridBagLayout());
		panelCentro.setOpaque(false);
		add(panelCentro, BorderLayout.CENTER);

		GridBagConstraints gbcMain = new GridBagConstraints();
		gbcMain.gridy = 0;
		gbcMain.weighty = 1.0;
		gbcMain.anchor = GridBagConstraints.CENTER;

		// --- COLUMNA IZQUIERDA: LOGO ---
		ImageIcon iconOriginal = new ImageIcon(RegistrarEmpleado.class.getResource("/imgenes/logo2.png"));
		Image imgEscalada = iconOriginal.getImage().getScaledInstance(500, 700, Image.SCALE_SMOOTH);
		JLabel lblLogo = new JLabel(new ImageIcon(imgEscalada));
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);

		gbcMain.gridx = 0;
		gbcMain.weightx = 0.5;
		gbcMain.fill = GridBagConstraints.NONE;
		gbcMain.insets = new Insets(0, 10, 0, 20);
		panelCentro.add(lblLogo, gbcMain);

		// --- COLUMNA DERECHA: FORMULARIO DE ANCHO COMPACTO ---
		JPanel panelForm = new JPanel(new GridBagLayout());
		panelForm.setOpaque(false);

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.fill = GridBagConstraints.NONE;
		gbc.anchor = GridBagConstraints.WEST;

		Font fuenteLabel = new Font("Tahoma", Font.BOLD, 20);
		Font fuenteInput = new Font("Tahoma", Font.PLAIN, 18);
		Dimension dimInput = new Dimension(370, 40);

		int fila = 0;

		// Nombre
		gbc.gridy = fila++;
		gbc.insets = new Insets(4, 0, 5, 0);
		panelForm.add(crearLabel("Nombre:", fuenteLabel), gbc);

		txtNombre = crearCampoTexto(fuenteInput, dimInput);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 14, 0);
		panelForm.add(txtNombre, gbc);

		// Apellido
		gbc.gridy = fila++;
		gbc.insets = new Insets(4, 0, 5, 0);
		panelForm.add(crearLabel("Apellido:", fuenteLabel), gbc);

		txtApellido = crearCampoTexto(fuenteInput, dimInput);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 14, 0);
		panelForm.add(txtApellido, gbc);

		// DNI
		gbc.gridy = fila++;
		gbc.insets = new Insets(4, 0, 5, 0);
		panelForm.add(crearLabel("DNI:", fuenteLabel), gbc);

		txtDni = crearCampoTexto(fuenteInput, dimInput);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 14, 0);
		panelForm.add(txtDni, gbc);

		// Contraseña
		gbc.gridy = fila++;
		gbc.insets = new Insets(4, 0, 5, 0);
		panelForm.add(crearLabel("Contraseña:", fuenteLabel), gbc);

		txtContrasena = crearCampoPassword(fuenteInput, dimInput);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 14, 0);
		panelForm.add(txtContrasena, gbc);

		// Repetir Contraseña
		gbc.gridy = fila++;
		gbc.insets = new Insets(4, 0, 5, 0);
		panelForm.add(crearLabel("Repetir Contraseña:", fuenteLabel), gbc);

		txtRepetirContrasena = crearCampoPassword(fuenteInput, dimInput);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 16, 0);
		panelForm.add(txtRepetirContrasena, gbc);

		// Sueldo Fijo
		chkSueldoFijo = new JCheckBox("Tiene Sueldo Fijo");
		chkSueldoFijo.setForeground(Color.YELLOW);
		chkSueldoFijo.setOpaque(false);
		chkSueldoFijo.setFont(new Font("Tahoma", Font.BOLD, 19));
		chkSueldoFijo.setFocusPainted(false);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 22, 0);
		panelForm.add(chkSueldoFijo, gbc);

		// Botón Crear Usuario (compacto y centrado)
		Dimension dimBtn = new Dimension(250, 48);
		JButton btnCrearUsuario = new JButton("Crear Usuario");
		btnCrearUsuario.setIcon(new ImageIcon(RegistrarEmpleado.class.getResource("/imgenes/icono de crear cuenta.png")));
		btnCrearUsuario.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnCrearUsuario.setIconTextGap(10);
		btnCrearUsuario.setPreferredSize(dimBtn);
		btnCrearUsuario.setMinimumSize(dimBtn);
		btnCrearUsuario.setBackground(new Color(240, 240, 240));
		btnCrearUsuario.setForeground(Color.BLACK);
		btnCrearUsuario.setFocusPainted(false);
		btnCrearUsuario.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		btnCrearUsuario.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

		btnCrearUsuario.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnCrearUsuario.setBackground(new Color(60, 63, 65));
				btnCrearUsuario.setForeground(Color.WHITE);
			}

			public void mouseExited(MouseEvent e) {
				btnCrearUsuario.setBackground(new Color(240, 240, 240));
				btnCrearUsuario.setForeground(Color.BLACK);
			}
		});

		btnCrearUsuario.addActionListener(e -> {
			String nombre = txtNombre.getText().trim();
			String apellido = txtApellido.getText().trim();
			String dni = txtDni.getText().trim();
			String pass1 = new String(txtContrasena.getPassword()).trim();
			String pass2 = new String(txtRepetirContrasena.getPassword()).trim();
			boolean sueldoFijo = chkSueldoFijo.isSelected();

			if (nombre.isEmpty() || apellido.isEmpty() || dni.isEmpty() || pass1.isEmpty() || pass2.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Todos los campos deben estar completos.", "Error",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			if (!pass1.equals(pass2)) {
				JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error de validación",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			Empleado nuevo = new Empleado(nombre, apellido, dni, pass1, sueldoFijo);

			EmpleadoControlador controlador = new EmpleadoControlador("Agencia.db");
			if (controlador.registrarEmpleado(nuevo)) {
				JOptionPane.showMessageDialog(this, "Empleado registrado correctamente.");
				txtNombre.setText("");
				txtApellido.setText("");
				txtDni.setText("");
				txtContrasena.setText("");
				txtRepetirContrasena.setText("");
				chkSueldoFijo.setSelected(false);
			} else {
				JOptionPane.showMessageDialog(this, "Error al registrar empleado.", "Error",
						JOptionPane.ERROR_MESSAGE);
			}
			controlador.cerrarConexion();
		});

		gbc.gridy = fila++;
		gbc.anchor = GridBagConstraints.CENTER;
		gbc.insets = new Insets(4, 0, 0, 0);
		panelForm.add(btnCrearUsuario, gbc);

		gbcMain.gridx = 1;
		gbcMain.weightx = 0.5;
		gbcMain.fill = GridBagConstraints.NONE;
		gbcMain.insets = new Insets(0, 20, 0, 30);
		panelCentro.add(panelForm, gbcMain);
	}

	private JLabel crearLabel(String texto, Font fuente) {
		JLabel lbl = new JLabel(texto);
		lbl.setForeground(Color.WHITE);
		lbl.setFont(fuente);
		return lbl;
	}

	private JTextField crearCampoTexto(Font fuente, Dimension dim) {
		JTextField txt = new JTextField();
		txt.setFont(fuente);
		txt.setPreferredSize(dim);
		txt.setMinimumSize(dim);
		return txt;
	}

	private JPasswordField crearCampoPassword(Font fuente, Dimension dim) {
		JPasswordField txt = new JPasswordField();
		txt.setFont(fuente);
		txt.setPreferredSize(dim);
		txt.setMinimumSize(dim);
		return txt;
	}
}