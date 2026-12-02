package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import Controlador.EmpleadoControlador;
import Modelo.Empleado;

public class EditarEmpleado extends PanelFondoPatron {

	private static final long serialVersionUID = 1L;

	private JComboBox<Empleado> cmbEmpleados;
	private JTextField txtNombre, txtApellido, txtDni;
	private JPasswordField txtContraseniaActual, txtNuevaContrasenia;
	private JCheckBox chkCambiarContrasenia, chkSueldoFijo;
	private final EmpleadoControlador empleadoControlador = new EmpleadoControlador("Agencia.db");

	public EditarEmpleado() {
		setLayout(new BorderLayout(20, 10));
		setBorder(new EmptyBorder(25, 35, 35, 35));

		// ================== TÍTULO SUPERIOR ==================
		JLabelConContorno lblEditarEmpleado = new JLabelConContorno("Editar Empleado");
		lblEditarEmpleado.setHorizontalAlignment(SwingConstants.CENTER);
		lblEditarEmpleado.setForeground(Color.WHITE);
		lblEditarEmpleado.setFont(new Font("Tahoma", Font.BOLD, 38));
		add(lblEditarEmpleado, BorderLayout.NORTH);

		// ================== CONTENIDO EN 3 COLUMNAS ==================
		JPanel panelCentro = new JPanel(new GridBagLayout());
		panelCentro.setOpaque(false);
		add(panelCentro, BorderLayout.CENTER);

		GridBagConstraints gbcMain = new GridBagConstraints();
		gbcMain.gridy = 0;
		gbcMain.weighty = 1.0;
		gbcMain.anchor = GridBagConstraints.CENTER;
		gbcMain.fill = GridBagConstraints.NONE;

		Font fuenteLabel = new Font("Tahoma", Font.BOLD, 20);
		Font fuenteInput = new Font("Tahoma", Font.PLAIN, 18);

		// --- COLUMNA 1: SELECTOR Y BOTONES COMPACTOS ---
		JPanel panelAcciones = new JPanel(new GridBagLayout());
		panelAcciones.setOpaque(false);

		GridBagConstraints gbcIzq = new GridBagConstraints();
		gbcIzq.gridx = 0;
		gbcIzq.fill = GridBagConstraints.NONE;
		gbcIzq.anchor = GridBagConstraints.WEST;

		gbcIzq.gridy = 0;
		gbcIzq.insets = new Insets(0, 0, 8, 0);
		panelAcciones.add(crearLabel("Seleccionar Empleado:", fuenteLabel), gbcIzq);

		Dimension dimCombo = new Dimension(260, 40);
		cmbEmpleados = new JComboBox<>();
		cmbEmpleados.setFont(fuenteInput);
		cmbEmpleados.setPreferredSize(dimCombo);
		cmbEmpleados.setMinimumSize(dimCombo);
		gbcIzq.gridy = 1;
		gbcIzq.insets = new Insets(0, 0, 22, 0);
		panelAcciones.add(cmbEmpleados, gbcIzq);

		JSeparator sep = new JSeparator();
		sep.setForeground(new Color(255, 190, 190));
		sep.setPreferredSize(new Dimension(260, 2));
		gbcIzq.gridy = 2;
		gbcIzq.insets = new Insets(0, 0, 24, 0);
		panelAcciones.add(sep, gbcIzq);

		gbcIzq.anchor = GridBagConstraints.CENTER;

		JButton btnGuardar = crearBoton("Guardar Cambios", "/imgenes/icono de guardar.png");
		btnGuardar.addActionListener(e -> guardarCambios());
		gbcIzq.gridy = 3;
		gbcIzq.insets = new Insets(0, 0, 16, 0);
		panelAcciones.add(btnGuardar, gbcIzq);

		JButton btnEliminar = crearBoton("Eliminar Empleado", "/imgenes/icono eliminar.png");
		btnEliminar.addActionListener(e -> eliminarEmpleado());
		gbcIzq.gridy = 4;
		gbcIzq.insets = new Insets(0, 0, 0, 0);
		panelAcciones.add(btnEliminar, gbcIzq);

		gbcMain.gridx = 0;
		gbcMain.weightx = 0.30;
		gbcMain.insets = new Insets(0, 10, 0, 15);
		panelCentro.add(panelAcciones, gbcMain);

		// --- COLUMNA 2: FORMULARIO DE DATOS ---
		JPanel panelForm = new JPanel(new GridBagLayout());
		panelForm.setOpaque(false);

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.fill = GridBagConstraints.NONE;
		gbc.anchor = GridBagConstraints.WEST;

		Dimension dimInput = new Dimension(340, 38);
		int fila = 0;

		// Nombre
		gbc.gridy = fila++;
		gbc.insets = new Insets(2, 0, 5, 0);
		panelForm.add(crearLabel("Nombre:", fuenteLabel), gbc);

		txtNombre = crearCampoTexto(fuenteInput, dimInput);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 13, 0);
		panelForm.add(txtNombre, gbc);

		// Apellido
		gbc.gridy = fila++;
		gbc.insets = new Insets(2, 0, 5, 0);
		panelForm.add(crearLabel("Apellido:", fuenteLabel), gbc);

		txtApellido = crearCampoTexto(fuenteInput, dimInput);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 13, 0);
		panelForm.add(txtApellido, gbc);

		// DNI
		gbc.gridy = fila++;
		gbc.insets = new Insets(2, 0, 5, 0);
		panelForm.add(crearLabel("DNI:", fuenteLabel), gbc);

		txtDni = crearCampoTexto(fuenteInput, dimInput);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 13, 0);
		panelForm.add(txtDni, gbc);

		// Contraseña actual
		gbc.gridy = fila++;
		gbc.insets = new Insets(2, 0, 5, 0);
		panelForm.add(crearLabel("Contraseña actual:", fuenteLabel), gbc);

		txtContraseniaActual = crearCampoPassword(fuenteInput, dimInput);
		txtContraseniaActual.setEditable(false);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 10, 0);
		panelForm.add(txtContraseniaActual, gbc);

		// Checkbox cambiar contraseña
		chkCambiarContrasenia = new JCheckBox("Cambiar contraseña");
		chkCambiarContrasenia.setForeground(Color.YELLOW);
		chkCambiarContrasenia.setOpaque(false);
		chkCambiarContrasenia.setFont(new Font("Tahoma", Font.BOLD, 18));
		chkCambiarContrasenia.setFocusPainted(false);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 8, 0);
		panelForm.add(chkCambiarContrasenia, gbc);

		// Nueva contraseña
		gbc.gridy = fila++;
		gbc.insets = new Insets(2, 0, 5, 0);
		panelForm.add(crearLabel("Nueva contraseña:", fuenteLabel), gbc);

		txtNuevaContrasenia = crearCampoPassword(fuenteInput, dimInput);
		txtNuevaContrasenia.setEnabled(false);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 14, 0);
		panelForm.add(txtNuevaContrasenia, gbc);

		chkCambiarContrasenia.addActionListener(e -> {
			boolean cambiar = chkCambiarContrasenia.isSelected();
			txtNuevaContrasenia.setEnabled(cambiar);
			if (!cambiar) {
				txtNuevaContrasenia.setText("");
			} else {
				txtNuevaContrasenia.requestFocus();
			}
		});

		// Sueldo Fijo
		chkSueldoFijo = new JCheckBox("Tiene Sueldo Fijo");
		chkSueldoFijo.setForeground(Color.WHITE);
		chkSueldoFijo.setOpaque(false);
		chkSueldoFijo.setFont(new Font("Tahoma", Font.BOLD, 19));
		chkSueldoFijo.setFocusPainted(false);
		gbc.gridy = fila++;
		gbc.insets = new Insets(0, 0, 0, 0);
		panelForm.add(chkSueldoFijo, gbc);

		gbcMain.gridx = 1;
		gbcMain.weightx = 0.40;
		gbcMain.insets = new Insets(0, 15, 0, 15);
		panelCentro.add(panelForm, gbcMain);

		// --- COLUMNA 3: LOGO A LA DERECHA ---
		ImageIcon iconOriginal = new ImageIcon(EditarEmpleado.class.getResource("/imgenes/logo2.png"));
		Image imgEscalada = iconOriginal.getImage().getScaledInstance(500, 700, Image.SCALE_SMOOTH);
		JLabel lblLogo = new JLabel(new ImageIcon(imgEscalada));
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);

		gbcMain.gridx = 2;
		gbcMain.weightx = 0.30;
		gbcMain.insets = new Insets(0, 10, 0, 10);
		panelCentro.add(lblLogo, gbcMain);

		// Eventos del combo
		cmbEmpleados.addActionListener(e -> {
			Empleado sel = (Empleado) cmbEmpleados.getSelectedItem();
			if (sel != null) {
				Empleado emp = empleadoControlador.buscarPorDni(sel.getDni());
				cargarCampos(emp != null ? emp : sel);
			} else {
				limpiarCampos();
			}
		});

		cargarEmpleadosEnCombo();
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

	private JButton crearBoton(String texto, String rutaIcono) {
		Dimension dimBtn = new Dimension(230, 46);
		JButton btn = new JButton(texto);
		btn.setIcon(new ImageIcon(EditarEmpleado.class.getResource(rutaIcono)));
		btn.setFont(new Font("Tahoma", Font.BOLD, 16));
		btn.setIconTextGap(10);
		btn.setPreferredSize(dimBtn);
		btn.setMinimumSize(dimBtn);
		btn.setBackground(new Color(240, 240, 240));
		btn.setForeground(Color.BLACK);
		btn.setFocusPainted(false);
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		btn.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btn.setBackground(new Color(60, 63, 65));
				btn.setForeground(Color.WHITE);
			}

			public void mouseExited(MouseEvent e) {
				btn.setBackground(new Color(240, 240, 240));
				btn.setForeground(Color.BLACK);
			}
		});
		return btn;
	}

	private void guardarCambios() {
		Empleado sel = (Empleado) cmbEmpleados.getSelectedItem();
		if (sel == null) {
			JOptionPane.showMessageDialog(this, "Seleccione un empleado.");
			return;
		}
		String nombre = txtNombre.getText().trim();
		String apellido = txtApellido.getText().trim();
		String dni = txtDni.getText().trim();
		boolean sueldoFijo = chkSueldoFijo.isSelected();

		String contraseniaFinal;
		if (chkCambiarContrasenia.isSelected()) {
			contraseniaFinal = new String(txtNuevaContrasenia.getPassword()).trim();
			if (contraseniaFinal.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Ingresá la nueva contraseña o desmarcá la opción.");
				return;
			}
		} else {
			contraseniaFinal = new String(txtContraseniaActual.getPassword()).trim();
		}

		if (nombre.isEmpty() || apellido.isEmpty() || dni.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Nombre, Apellido y DNI son obligatorios.");
			return;
		}

		Empleado mod = new Empleado(sel.getId(), nombre, apellido, dni, contraseniaFinal, sueldoFijo);
		boolean ok = empleadoControlador.actualizarEmpleado(mod);

		if (ok) {
			JOptionPane.showMessageDialog(this, "Empleado actualizado correctamente.");
			chkCambiarContrasenia.setSelected(false);
			txtNuevaContrasenia.setText("");
			txtNuevaContrasenia.setEnabled(false);
			cargarEmpleadosEnCombo();
			seleccionarEnComboPorDni(dni);
		} else {
			JOptionPane.showMessageDialog(this, "No se pudo actualizar el empleado.");
		}
	}

	private void eliminarEmpleado() {
		Empleado sel = (Empleado) cmbEmpleados.getSelectedItem();
		if (sel == null) {
			JOptionPane.showMessageDialog(this, "Seleccione un empleado.");
			return;
		}
		int confirm = JOptionPane.showConfirmDialog(this,
				"¿Eliminar a " + sel.getNombre() + " " + sel.getApellido() + " (DNI: " + sel.getDni() + ")?",
				"Confirmar eliminación", JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			boolean eliminado = empleadoControlador.eliminarPorDni(sel.getDni());
			if (eliminado) {
				JOptionPane.showMessageDialog(this, "Empleado eliminado correctamente.");
				limpiarCampos();
				cargarEmpleadosEnCombo();
			} else {
				JOptionPane.showMessageDialog(this, "Error al eliminar el empleado.");
			}
		}
	}

	private void cargarCampos(Empleado emp) {
		txtNombre.setText(emp.getNombre());
		txtApellido.setText(emp.getApellido());
		txtDni.setText(emp.getDni());
		txtContraseniaActual.setText(emp.getContrasena());
		chkSueldoFijo.setSelected(emp.isSueldoFijo());
		chkCambiarContrasenia.setSelected(false);
		txtNuevaContrasenia.setText("");
		txtNuevaContrasenia.setEnabled(false);
	}

	private void limpiarCampos() {
		txtNombre.setText("");
		txtApellido.setText("");
		txtDni.setText("");
		txtContraseniaActual.setText("");
		txtNuevaContrasenia.setText("");
		chkCambiarContrasenia.setSelected(false);
		txtNuevaContrasenia.setEnabled(false);
		chkSueldoFijo.setSelected(false);
		txtNombre.requestFocus();
	}

	public void cargarEmpleadosEnCombo() {
		List<Empleado> empleados = empleadoControlador.obtenerTodosLosEmpleados();
		DefaultComboBoxModel<Empleado> modelo = new DefaultComboBoxModel<>();
		for (Empleado emp : empleados) {
			modelo.addElement(emp);
		}
		cmbEmpleados.setModel(modelo);

		cmbEmpleados.setRenderer(new DefaultListCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getListCellRendererComponent(JList<?> list, Object value, int index,
					boolean isSelected, boolean cellHasFocus) {
				super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
				if (value instanceof Empleado) {
					Empleado emp = (Empleado) value;
					setText(emp.getNombre() + " " + emp.getApellido());
				}
				return this;
			}
		});

		if (cmbEmpleados.getItemCount() > 0) {
			cmbEmpleados.setSelectedIndex(0);
			Empleado sel = (Empleado) cmbEmpleados.getSelectedItem();
			if (sel != null) {
				cargarCampos(sel);
			}
		} else {
			limpiarCampos();
		}
	}

	private void seleccionarEnComboPorDni(String dni) {
		ComboBoxModel<Empleado> model = cmbEmpleados.getModel();
		for (int i = 0; i < model.getSize(); i++) {
			Empleado e = model.getElementAt(i);
			if (e != null && dni.equals(e.getDni())) {
				cmbEmpleados.setSelectedIndex(i);
				return;
			}
		}
	}
}