package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import Controlador.ConfiguracionBD;
import Controlador.EmpleadoControlador;
import Controlador.HorarioControlador;
import Controlador.SueldoControlador;
import Modelo.Empleado;
import Modelo.Horarios;
import Modelo.Sueldo;

public class GestionEmpleado extends PanelFondoPatron {

	private static final long serialVersionUID = 1L;
	private JComboBox<String> cmbMes;
	private JComboBox<String> cmbAnio;
	private JLabel lblValorHora, lblSueldoFijo, lblHorasBase, lblValorHoraExtra, lblModalidad;
	private JTextField txtValorHora, txtSueldoFijo, txtHorasBase, txtValorHoraExtra;
	private JTable tablaHorarios;
	private DefaultTableModel modeloTabla;
	private JLabel lblEmpleado;
	private SueldoControlador sueldoControlador;
	private Empleado empleado;
	private JTextField txtResultado;
	private EmpleadoControlador empleadoControlador;
	private JComboBox<Empleado> comboBox;
	private JTextField txtDni;

	@SuppressWarnings("serial")
	public GestionEmpleado() {

		sueldoControlador = new SueldoControlador();
		empleadoControlador = new EmpleadoControlador("sqlite:Agencia.db");
		txtDni = new JTextField();

		setLayout(new BorderLayout(15, 10));
		setBorder(new EmptyBorder(15, 20, 20, 20));

		// ================== TÍTULO SUPERIOR ==================
		JLabel lblTitulo = new JLabelConContorno("Gestión de Empleado");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 34));
		add(lblTitulo, BorderLayout.NORTH);

		// ================== PANEL IZQUIERDO (CONTROLES Y SUELDO) ==================
		JPanel panelIzq = new JPanel(null);
		panelIzq.setOpaque(false);
		panelIzq.setPreferredSize(new Dimension(265, 650));
		add(panelIzq, BorderLayout.WEST);

		lblEmpleado = new JLabel("Empleado:");
		lblEmpleado.setForeground(Color.WHITE);
		lblEmpleado.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblEmpleado.setBounds(10, 10, 245, 25);
		panelIzq.add(lblEmpleado);

		comboBox = new JComboBox<>();
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
		comboBox.setBounds(10, 38, 240, 28);
		panelIzq.add(comboBox);

		JLabel lblDni = new JLabel("DNI:");
		lblDni.setForeground(Color.WHITE);
		lblDni.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblDni.setBounds(10, 76, 50, 25);
		panelIzq.add(lblDni);

		txtDni.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtDni.setBounds(60, 76, 190, 26);
		txtDni.setEditable(false);
		panelIzq.add(txtDni);

		lblModalidad = new JLabel("Modalidad: Por Hora");
		lblModalidad.setForeground(Color.YELLOW);
		lblModalidad.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblModalidad.setBounds(10, 112, 240, 22);
		panelIzq.add(lblModalidad);

		JLabel lblAnio = new JLabel("Año:");
		lblAnio.setForeground(Color.WHITE);
		lblAnio.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblAnio.setBounds(10, 148, 50, 26);
		panelIzq.add(lblAnio);

		int anioInicio = 2024;
		int anioFin = LocalDate.now().getYear() + 1;
		List<String> listaAnios = new ArrayList<>();
		for (int a = anioInicio; a <= anioFin; a++) {
			listaAnios.add(String.valueOf(a));
		}
		cmbAnio = new JComboBox<>(listaAnios.toArray(new String[0]));
		cmbAnio.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cmbAnio.setBounds(60, 148, 80, 26);
		panelIzq.add(cmbAnio);

		JLabel lblMes = new JLabel("Mes:");
		lblMes.setForeground(Color.WHITE);
		lblMes.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblMes.setBounds(150, 148, 45, 26);
		panelIzq.add(lblMes);

		cmbMes = new JComboBox<>(
				new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" });
		cmbMes.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cmbMes.setBounds(195, 148, 55, 26);
		panelIzq.add(cmbMes);

		JButton btnConsultar = crearBoton("Ver Horarios", "/imgenes/icono de historial.png", 10, 192, 240, 38);
		btnConsultar.addActionListener(e -> cargarHorarios());
		panelIzq.add(btnConsultar);

		JButton btnFeriado = crearBoton("Día Feriado", "/imgenes/icono de reservas.png", 10, 242, 240, 38);
		btnFeriado.addActionListener(e -> {
			int filaSeleccionada = tablaHorarios.getSelectedRow();
			if (filaSeleccionada != -1) {
				int horarioId = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
				String valorActual = (String) modeloTabla.getValueAt(filaSeleccionada, 5);
				boolean nuevoValor = !valorActual.equalsIgnoreCase("SI");

				HorarioControlador hc = new HorarioControlador();
				boolean ok = hc.actualizarFeriado(horarioId, nuevoValor);
				hc.cerrarConexion();

				if (ok) {
					ConfiguracionBD.respaldoAutomaticoDiario();
					modeloTabla.setValueAt(nuevoValor ? "SI" : "NO", filaSeleccionada, 5);
					tablaHorarios.repaint();
					JOptionPane.showMessageDialog(null, "Feriado actualizado correctamente.");
				} else {
					JOptionPane.showMessageDialog(null, "Error al actualizar feriado.");
				}
			} else {
				JOptionPane.showMessageDialog(null, "Seleccioná una fila primero.");
			}
		});
		panelIzq.add(btnFeriado);

		JSeparator sep = new JSeparator();
		sep.setForeground(new Color(255, 190, 190));
		sep.setBounds(10, 300, 240, 2);
		panelIzq.add(sep);

		JButton btnSueldo = crearBoton("Calcular Sueldo", "/imgenes/icono dinero.png", 10, 320, 240, 38);
		btnSueldo.addActionListener(e -> calcularSueldo());
		panelIzq.add(btnSueldo);

		// Campos POR HORA
		lblValorHora = new JLabel("Valor por hora ($):");
		lblValorHora.setForeground(Color.WHITE);
		lblValorHora.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblValorHora.setBounds(10, 375, 145, 26);
		panelIzq.add(lblValorHora);

		txtValorHora = new JTextField();
		txtValorHora.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtValorHora.setBounds(155, 375, 95, 26);
		panelIzq.add(txtValorHora);

		// Campos SUELDO FIJO
		lblSueldoFijo = new JLabel("Sueldo Fijo ($):");
		lblSueldoFijo.setForeground(Color.WHITE);
		lblSueldoFijo.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblSueldoFijo.setBounds(10, 375, 130, 26);
		panelIzq.add(lblSueldoFijo);

		txtSueldoFijo = new JTextField();
		txtSueldoFijo.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtSueldoFijo.setBounds(145, 375, 105, 26);
		panelIzq.add(txtSueldoFijo);

		lblHorasBase = new JLabel("Horas Base:");
		lblHorasBase.setForeground(Color.WHITE);
		lblHorasBase.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblHorasBase.setBounds(10, 412, 130, 26);
		panelIzq.add(lblHorasBase);

		txtHorasBase = new JTextField();
		txtHorasBase.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtHorasBase.setBounds(145, 412, 105, 26);
		panelIzq.add(txtHorasBase);

		lblValorHoraExtra = new JLabel("Hora Extra ($):");
		lblValorHoraExtra.setForeground(Color.WHITE);
		lblValorHoraExtra.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblValorHoraExtra.setBounds(10, 449, 130, 26);
		panelIzq.add(lblValorHoraExtra);

		txtValorHoraExtra = new JTextField();
		txtValorHoraExtra.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtValorHoraExtra.setBounds(145, 449, 105, 26);
		panelIzq.add(txtValorHoraExtra);

		txtResultado = new JTextField();
		txtResultado.setBounds(10, 495, 240, 34);
		txtResultado.setFont(new Font("Tahoma", Font.BOLD, 17));
		txtResultado.setEditable(false);
		txtResultado.setHorizontalAlignment(JTextField.CENTER);
		panelIzq.add(txtResultado);

		JButton btnPDFSueldo = crearBoton("Generar PDF", "/imgenes/icono de reportes.png", 10, 545, 240, 40);
		btnPDFSueldo.addActionListener(e -> abrirVistaPreviaYGenerarPDF());
		panelIzq.add(btnPDFSueldo);

		// ================== PANEL CENTRAL (TABLA EXPANDIBLE) ==================
		modeloTabla = new DefaultTableModel(
				new String[] { "ID", "Fecha", "Turno", "Entrada", "Salida", "Feriado", "Observaciones" }, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tablaHorarios = new JTable(modeloTabla);
		tablaHorarios.setFont(new Font("Arial", Font.PLAIN, 14));
		tablaHorarios.setRowHeight(26);
		tablaHorarios.setShowGrid(true);
		tablaHorarios.setGridColor(Color.LIGHT_GRAY);
		tablaHorarios.setIntercellSpacing(new Dimension(1, 1));

		ocultarColumnaId();

		JTableHeader header = tablaHorarios.getTableHeader();
		header.setFont(new Font("Segoe UI", Font.BOLD, 15));
		header.setBackground(new Color(180, 0, 10));
		header.setForeground(Color.WHITE);
		header.setReorderingAllowed(false);

		tablaHorarios.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
					boolean hasFocus, int row, int column) {

				Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				setHorizontalAlignment(SwingConstants.CENTER);

				String ent = table.getValueAt(row, 3) != null ? table.getValueAt(row, 3).toString().trim() : "";
				String sal = table.getValueAt(row, 4) != null ? table.getValueAt(row, 4).toString().trim() : "";
				Object ferObj = table.getValueAt(row, 5);
				boolean esFeriado = ferObj != null && ferObj.toString().equalsIgnoreCase("SI");

				boolean malHorario = false;
				if ((!ent.isEmpty() && sal.isEmpty()) || (ent.isEmpty() && !sal.isEmpty())) {
					malHorario = true;
				} else if (!ent.isEmpty() && !sal.isEmpty()) {
					try {
						if (!LocalTime.parse(sal).isAfter(LocalTime.parse(ent))) {
							malHorario = true;
						}
					} catch (Exception ignored) {
						malHorario = true;
					}
				}

				if (isSelected) {
					c.setBackground(new Color(184, 207, 229));
				} else if (malHorario) {
					c.setBackground(new Color(255, 190, 190));
				} else if (esFeriado) {
					c.setBackground(new Color(255, 230, 200));
				} else {
					c.setBackground(row % 2 == 0 ? new Color(245, 245, 245) : new Color(230, 230, 230));
				}

				return c;
			}
		});

		tablaHorarios.addMouseMotionListener(new MouseMotionAdapter() {
			public void mouseMoved(MouseEvent e) {
				int row = tablaHorarios.rowAtPoint(e.getPoint());
				int col = tablaHorarios.columnAtPoint(e.getPoint());
				if (row > -1 && col > -1) {
					Object value = tablaHorarios.getValueAt(row, col);
					tablaHorarios.setToolTipText(value != null ? value.toString() : "");
				}
			}
		});

		tablaHorarios.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int fila = tablaHorarios.rowAtPoint(e.getPoint());
				int col = tablaHorarios.columnAtPoint(e.getPoint());
				if (fila != -1 && col == 6) {
					Object obsObj = tablaHorarios.getValueAt(fila, 6);
					String obs = obsObj != null ? obsObj.toString().trim() : "";
					if (obs.isEmpty()) {
						obs = "Sin observaciones registradas para este día.";
					}
					String fecha = tablaHorarios.getValueAt(fila, 1).toString();
					String turno = tablaHorarios.getValueAt(fila, 2).toString();
					mostrarDetalleObservacion(fecha, turno, obs);
				}
			}
		});

		JScrollPane scrollTabla = new JScrollPane(tablaHorarios);
		scrollTabla.setBorder(BorderFactory.createLineBorder(new Color(120, 0, 5), 2));
		add(scrollTabla, BorderLayout.CENTER);

		// ================== PANEL DERECHO (ACCIONES Y AGUINALDO) ==================
		JPanel panelDer = new JPanel(null);
		panelDer.setOpaque(false);
		panelDer.setPreferredSize(new Dimension(240, 650));
		add(panelDer, BorderLayout.EAST);

		JLabel lblLogoDer = new JLabel("");
		lblLogoDer.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogoDer.setIcon(new ImageIcon(GestionEmpleado.class.getResource("/imgenes/icono logo 23.png")));
		lblLogoDer.setBounds(5, 10, 230, 165);
		panelDer.add(lblLogoDer);

		JButton btnAguinaldo_1 = crearBoton("Calcular Aguinaldo 1°", "/imgenes/icono de aguinaldo.png", 5, 195, 230, 40);
		btnAguinaldo_1.addActionListener(e -> calcularYGenerarAguinaldoPDF(true));
		panelDer.add(btnAguinaldo_1);

		JButton btnCalcularAguinaldo = crearBoton("Calcular Aguinaldo 2°", "/imgenes/icono de aguinaldo.png", 5, 248, 230, 40);
		btnCalcularAguinaldo.addActionListener(e -> calcularYGenerarAguinaldoPDF(false));
		panelDer.add(btnCalcularAguinaldo);

		JSeparator sepDer = new JSeparator();
		sepDer.setForeground(new Color(255, 190, 190));
		sepDer.setBounds(5, 310, 230, 2);
		panelDer.add(sepDer);

		JButton btnModificar = crearBoton("Modificar Horario", "/imgenes/icono modificar.png", 5, 330, 230, 40);
		btnModificar.addActionListener(e -> {
			int fila = tablaHorarios.getSelectedRow();
			if (fila == -1) {
				JOptionPane.showMessageDialog(null, "Seleccioná una fila para modificar.");
				return;
			}
			mostrarVentanaEdicion(fila);
		});
		panelDer.add(btnModificar);

		JButton btnAgregarDia = crearBoton("Agregar Día", "/imgenes/icono de crear cuenta.png", 5, 383, 230, 40);
		btnAgregarDia.addActionListener(e -> mostrarVentanaAgregarDia());
		panelDer.add(btnAgregarDia);

		LocalDate hoy = LocalDate.now();
		cmbMes.setSelectedItem(String.format("%02d", hoy.getMonthValue()));
		cmbAnio.setSelectedItem(String.valueOf(hoy.getYear()));
		cargarEmpleadosEnCombo(comboBox, txtDni);
	}

	private JButton crearBoton(String texto, String rutaIcono, int x, int y, int w, int h) {
		JButton btn = new JButton(texto);
		btn.setIcon(new ImageIcon(GestionEmpleado.class.getResource(rutaIcono)));
		btn.setBackground(new Color(240, 240, 240));
		btn.setForeground(Color.BLACK);
		btn.setFocusPainted(false);
		btn.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn.setBounds(x, y, w, h);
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

	private void ocultarColumnaId() {
		tablaHorarios.getColumnModel().getColumn(0).setMinWidth(0);
		tablaHorarios.getColumnModel().getColumn(0).setMaxWidth(0);
		tablaHorarios.getColumnModel().getColumn(0).setWidth(0);
		tablaHorarios.getColumnModel().getColumn(0).setPreferredWidth(0);
	}

	private void mostrarDetalleObservacion(String fecha, String turno, String observacion) {
		JDialog dlg = new JDialog((Frame) null, "Detalle de Observación", true);
		dlg.setSize(450, 300);
		dlg.setLayout(new BorderLayout());
		dlg.setResizable(false);

		JPanel header = new JPanel(new BorderLayout());
		header.setBackground(new Color(180, 0, 10));
		header.setBorder(new EmptyBorder(12, 16, 12, 16));

		JLabel lblTit = new JLabel("Observación del " + fecha + " (" + turno + ")");
		lblTit.setForeground(Color.WHITE);
		lblTit.setFont(new Font("Tahoma", Font.BOLD, 16));
		header.add(lblTit, BorderLayout.CENTER);
		dlg.add(header, BorderLayout.NORTH);

		JTextArea area = new JTextArea(observacion);
		area.setEditable(false);
		area.setLineWrap(true);
		area.setWrapStyleWord(true);
		area.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		area.setBackground(new Color(250, 250, 250));
		area.setForeground(new Color(35, 35, 35));
		area.setBorder(new EmptyBorder(12, 14, 12, 14));

		JScrollPane scroll = new JScrollPane(area);
		scroll.setBorder(new EmptyBorder(10, 14, 5, 14));
		dlg.add(scroll, BorderLayout.CENTER);

		JPanel sur = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		sur.setBackground(Color.WHITE);
		sur.setBorder(new EmptyBorder(4, 14, 10, 14));

		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnCerrar.setBackground(new Color(180, 0, 10));
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setFocusPainted(false);
		btnCerrar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnCerrar.setPreferredSize(new Dimension(110, 34));
		btnCerrar.addActionListener(ev -> dlg.dispose());

		sur.add(btnCerrar);
		dlg.add(sur, BorderLayout.SOUTH);

		dlg.setLocationRelativeTo(this);
		dlg.setVisible(true);
	}

	private void actualizarCamposSegunModalidad(Empleado emp) {
		boolean esFijo = emp != null && emp.isSueldoFijo();

		lblModalidad.setText(esFijo ? "Modalidad: Sueldo Fijo" : "Modalidad: Por Hora");

		lblValorHora.setVisible(!esFijo);
		txtValorHora.setVisible(!esFijo);

		lblSueldoFijo.setVisible(esFijo);
		txtSueldoFijo.setVisible(esFijo);
		lblHorasBase.setVisible(esFijo);
		txtHorasBase.setVisible(esFijo);
		lblValorHoraExtra.setVisible(esFijo);
		txtValorHoraExtra.setVisible(esFijo);

		txtResultado.setText("");
	}

	private static class ResumenSueldo {
		boolean esSueldoFijo;
		double horasNormales;
		double horasFeriadoReales;
		double horasFeriadoComputadas;
		double totalHorasComputadas;
		double valorHora;
		double sueldoFijoBase;
		double horasBase;
		double horasExtras;
		double valorHoraExtra;
		double montoHorasExtras;
		double sueldoTotal;
	}

	private ResumenSueldo calcularResumen(Empleado empSel, List<Horarios> listaHorarios) {
		ResumenSueldo r = new ResumenSueldo();
		r.esSueldoFijo = empSel.isSueldoFijo();

		for (Horarios h : listaHorarios) {
			if (h.getHoraEntrada() != null && h.getHoraSalida() != null && h.getHoraSalida().isAfter(h.getHoraEntrada())) {
				double horas = Duration.between(h.getHoraEntrada(), h.getHoraSalida()).toMinutes() / 60.0;
				if (h.isFeriado()) {
					r.horasFeriadoReales += horas;
				} else {
					r.horasNormales += horas;
				}
			}
		}

		r.horasFeriadoComputadas = r.horasFeriadoReales * 2.0;
		r.totalHorasComputadas = r.horasNormales + r.horasFeriadoComputadas;

		if (r.esSueldoFijo) {
			String sFijo = txtSueldoFijo.getText().trim();
			String sBase = txtHorasBase.getText().trim();
			String sExtra = txtValorHoraExtra.getText().trim();

			if (sFijo.isEmpty() || sBase.isEmpty() || sExtra.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Completá Sueldo Fijo, Horas Base y Valor Hora Extra.");
				return null;
			}
			try {
				r.sueldoFijoBase = Double.parseDouble(sFijo);
				r.horasBase = Double.parseDouble(sBase);
				r.valorHoraExtra = Double.parseDouble(sExtra);
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Ingresá valores numéricos válidos para sueldo fijo, horas base y hora extra.");
				return null;
			}

			r.horasExtras = Math.max(0.0, r.totalHorasComputadas - r.horasBase);
			r.montoHorasExtras = r.horasExtras * r.valorHoraExtra;
			r.sueldoTotal = r.sueldoFijoBase + r.montoHorasExtras;
			r.valorHora = r.valorHoraExtra;
		} else {
			String sValor = txtValorHora.getText().trim();
			if (sValor.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Por favor, ingresá un valor por hora.");
				return null;
			}
			try {
				r.valorHora = Double.parseDouble(sValor);
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "El valor por hora debe ser un número válido.");
				return null;
			}

			r.sueldoTotal = r.totalHorasComputadas * r.valorHora;
		}

		return r;
	}

	private void calcularSueldo() {
		Empleado empSel = obtenerEmpleadoSeleccionado();
		if (empSel == null) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar un empleado.");
			return;
		}

		int mes = Integer.parseInt((String) cmbMes.getSelectedItem());
		int anio = Integer.parseInt((String) cmbAnio.getSelectedItem());

		HorarioControlador hc = new HorarioControlador();
		List<Horarios> listaHorarios = hc.obtenerHorariosPorMes(empSel.getId(), mes, anio);
		hc.cerrarConexion();

		if (listaHorarios.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay horarios cargados para este mes.");
			return;
		}

		ResumenSueldo r = calcularResumen(empSel, listaHorarios);
		if (r == null) return;

		txtResultado.setText(String.format("$%,.2f", r.sueldoTotal));

		Sueldo sueldo = new Sueldo(empSel.getId(), mes, anio, r.valorHora, r.horasNormales, r.horasFeriadoComputadas, r.sueldoTotal);
		sueldoControlador.guardarOActualizarSueldo(sueldo);
		ConfiguracionBD.respaldoAutomaticoDiario();
	}

	private void abrirVistaPreviaYGenerarPDF() {
		Empleado empSel = obtenerEmpleadoSeleccionado();
		if (empSel == null) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar un empleado.");
			return;
		}
		this.empleado = empSel;

		String mesStr = cmbMes.getSelectedItem().toString();
		String anioStr = cmbAnio.getSelectedItem().toString();
		int mes = Integer.parseInt(mesStr);
		int anio = Integer.parseInt(anioStr);

		HorarioControlador hc = new HorarioControlador();
		List<Horarios> listaHorarios = hc.obtenerHorariosPorMes(empSel.getId(), mes, anio);
		hc.cerrarConexion();

		if (listaHorarios.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay horarios registrados para este mes.");
			return;
		}

		ResumenSueldo r = calcularResumen(empSel, listaHorarios);
		if (r == null) return;

		txtResultado.setText(String.format("$%,.2f", r.sueldoTotal));
		Sueldo sueldoBD = new Sueldo(empSel.getId(), mes, anio, r.valorHora, r.horasNormales, r.horasFeriadoComputadas, r.sueldoTotal);
		sueldoControlador.guardarOActualizarSueldo(sueldoBD);
		ConfiguracionBD.respaldoAutomaticoDiario();

		JDialog preview = new JDialog((Frame) null, "Vista Previa del Recibo de Sueldo", true);
		preview.setSize(860, 630);
		preview.setLayout(new BorderLayout());
		preview.getContentPane().setBackground(Color.WHITE);

		JPanel panelNorte = new JPanel(new BorderLayout());
		panelNorte.setBackground(new Color(180, 0, 10));
		panelNorte.setBorder(new EmptyBorder(14, 20, 14, 20));

		JLabel lblReciboTit = new JLabel("VISTA PREVIA — RECIBO DE SUELDO");
		lblReciboTit.setForeground(Color.WHITE);
		lblReciboTit.setFont(new Font("Tahoma", Font.BOLD, 20));
		panelNorte.add(lblReciboTit, BorderLayout.NORTH);

		JPanel panelDatosEmp = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 6));
		panelDatosEmp.setOpaque(false);
		JLabel lblDatosEmp = new JLabel(
				"<html><span style='color:#FFE600;'>Empleado:</span> <span style='color:white;'>" + empSel.getNombre() + " " + empSel.getApellido() +
				"</span>   |   <span style='color:#FFE600;'>DNI:</span> <span style='color:white;'>" + empSel.getDni() +
				"</span>   |   <span style='color:#FFE600;'>Período:</span> <span style='color:white;'>" + mesStr + "/" + anioStr +
				"</span>   |   <span style='color:#FFE600;'>Modalidad:</span> <span style='color:white;'>" + (r.esSueldoFijo ? "Sueldo Fijo" : "Por Hora") + "</span></html>");
		lblDatosEmp.setFont(new Font("Segoe UI", Font.BOLD, 14));
		panelDatosEmp.add(lblDatosEmp);
		panelNorte.add(panelDatosEmp, BorderLayout.SOUTH);

		preview.add(panelNorte, BorderLayout.NORTH);

		DefaultTableModel modeloPrev = new DefaultTableModel(
				new String[] { "Fecha", "Turno", "Entrada", "Salida", "Hs Reales", "Feriado", "Hs Comp.", "Observaciones" }, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int row, int col) { return false; }
		};

		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm");
		for (Horarios h : listaHorarios) {
			double hsReales = 0.0;
			if (h.getHoraEntrada() != null && h.getHoraSalida() != null && h.getHoraSalida().isAfter(h.getHoraEntrada())) {
				hsReales = Duration.between(h.getHoraEntrada(), h.getHoraSalida()).toMinutes() / 60.0;
			}
			double hsComp = h.isFeriado() ? hsReales * 2.0 : hsReales;

			modeloPrev.addRow(new Object[] {
					h.getFecha().toString(),
					h.getTurno(),
					h.getHoraEntrada() != null ? h.getHoraEntrada().format(fmt) : "-",
					h.getHoraSalida() != null ? h.getHoraSalida().format(fmt) : "-",
					String.format("%.2f", hsReales),
					h.isFeriado() ? "Sí (x2)" : "No",
					String.format("%.2f", hsComp),
					h.getObservaciones() != null ? h.getObservaciones() : ""
			});
		}

		JTable tblPrev = new JTable(modeloPrev);
		tblPrev.setRowHeight(25);
		tblPrev.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		tblPrev.setGridColor(new Color(220, 220, 220));

		JTableHeader hdrPrev = tblPrev.getTableHeader();
		hdrPrev.setBackground(new Color(55, 58, 60));
		hdrPrev.setForeground(Color.WHITE);
		hdrPrev.setFont(new Font("Segoe UI", Font.BOLD, 13));

		tblPrev.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
			private static final long serialVersionUID = 1L;
			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
					boolean hasFocus, int row, int column) {
				Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				setHorizontalAlignment(column == 7 ? SwingConstants.LEFT : SwingConstants.CENTER);
				String fer = table.getValueAt(row, 5).toString();
				if (isSelected) {
					c.setBackground(new Color(184, 207, 229));
				} else if (fer.startsWith("Sí")) {
					c.setBackground(new Color(255, 238, 210));
				} else {
					c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 246, 248));
				}
				return c;
			}
		});

		JScrollPane scrollPrev = new JScrollPane(tblPrev);
		scrollPrev.setBorder(new EmptyBorder(12, 16, 8, 16));
		scrollPrev.getViewport().setBackground(Color.WHITE);
		preview.add(scrollPrev, BorderLayout.CENTER);

		JPanel panelSur = new JPanel(new BorderLayout(10, 10));
		panelSur.setBackground(Color.WHITE);
		panelSur.setBorder(new EmptyBorder(6, 16, 14, 16));

		JPanel tarjetaResumen = new JPanel(new BorderLayout(15, 5));
		tarjetaResumen.setBackground(new Color(245, 246, 248));
		tarjetaResumen.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
				new EmptyBorder(12, 16, 12, 16)));

		String detalleIzq;
		if (r.esSueldoFijo) {
			detalleIzq = String.format(
					"<html><b>Horas Normales:</b> %.2f hs  |  <b>Horas Feriado:</b> %.2f hs (computan %.2f hs)<br>" +
					"<b>Total Horas Computadas:</b> %.2f hs<br>" +
					"<b>Sueldo Fijo Base (hasta %.2f hs):</b> $%,.2f  |  <b>Horas Extras:</b> %.2f hs x $%,.2f = $%,.2f</html>",
					r.horasNormales, r.horasFeriadoReales, r.horasFeriadoComputadas,
					r.totalHorasComputadas, r.horasBase, r.sueldoFijoBase,
					r.horasExtras, r.valorHoraExtra, r.montoHorasExtras);
		} else {
			detalleIzq = String.format(
					"<html><b>Horas Normales:</b> %.2f hs  |  <b>Horas Feriado:</b> %.2f hs (computan %.2f hs)<br>" +
					"<b>Total Horas Computadas:</b> %.2f hs  |  <b>Valor por Hora:</b> $%,.2f</html>",
					r.horasNormales, r.horasFeriadoReales, r.horasFeriadoComputadas,
					r.totalHorasComputadas, r.valorHora);
		}

		JLabel lblDetalle = new JLabel(detalleIzq);
		lblDetalle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblDetalle.setForeground(new Color(40, 40, 40));
		tarjetaResumen.add(lblDetalle, BorderLayout.CENTER);

		JPanel cajaTotal = new JPanel(new BorderLayout());
		cajaTotal.setBackground(new Color(0, 135, 60));
		cajaTotal.setBorder(new EmptyBorder(10, 18, 10, 18));

		JLabel lblTitTotal = new JLabel("TOTAL A COBRAR", SwingConstants.CENTER);
		lblTitTotal.setForeground(new Color(220, 255, 230));
		lblTitTotal.setFont(new Font("Tahoma", Font.BOLD, 12));
		cajaTotal.add(lblTitTotal, BorderLayout.NORTH);

		JLabel lblMontoTotal = new JLabel(String.format("$%,.2f", r.sueldoTotal), SwingConstants.CENTER);
		lblMontoTotal.setForeground(Color.WHITE);
		lblMontoTotal.setFont(new Font("Tahoma", Font.BOLD, 22));
		cajaTotal.add(lblMontoTotal, BorderLayout.CENTER);

		tarjetaResumen.add(cajaTotal, BorderLayout.EAST);
		panelSur.add(tarjetaResumen, BorderLayout.CENTER);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
		panelBotones.setBackground(Color.WHITE);

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnCancelar.setPreferredSize(new Dimension(120, 40));
		btnCancelar.setFocusPainted(false);
		btnCancelar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnCancelar.addActionListener(ev -> preview.dispose());

		JButton btnConfirmar = new JButton("Confirmar y Generar PDF");
		btnConfirmar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnConfirmar.setBackground(new Color(0, 140, 60));
		btnConfirmar.setForeground(Color.WHITE);
		btnConfirmar.setPreferredSize(new Dimension(235, 40));
		btnConfirmar.setFocusPainted(false);
		btnConfirmar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnConfirmar.addActionListener(ev -> {
			generarArchivoPDF(empSel, mesStr, anioStr, listaHorarios, r);
			preview.dispose();
		});

		panelBotones.add(btnCancelar);
		panelBotones.add(btnConfirmar);
		panelSur.add(panelBotones, BorderLayout.SOUTH);

		preview.add(panelSur, BorderLayout.SOUTH);
		preview.setLocationRelativeTo(this);
		preview.setVisible(true);
	}

	private void generarArchivoPDF(Empleado empSel, String mes, String anio, List<Horarios> listaHorarios, ResumenSueldo r) {
		try {
			Document document = new Document();
			String escritorio = obtenerRutaEscritorio();

			File carpetaEmpleados = new File(escritorio + File.separator + "Empleados Sueldos");
			if (!carpetaEmpleados.exists()) carpetaEmpleados.mkdir();

			String nombreCarpetaEmpleado = empSel.getNombre() + "_" + empSel.getApellido();
			File carpetaEmpleado = new File(carpetaEmpleados, nombreCarpetaEmpleado);
			if (!carpetaEmpleado.exists()) carpetaEmpleado.mkdir();

			String nombreArchivo = "Sueldo_" + mes + "_" + anio + ".pdf";
			File archivoPDF = new File(carpetaEmpleado, nombreArchivo);

			PdfWriter.getInstance(document, new FileOutputStream(archivoPDF));
			document.open();

			document.add(new Paragraph("Recibo de Sueldo"));
			document.add(new Paragraph("Empleado: " + empSel.getNombre() + " " + empSel.getApellido() + " (DNI: " + empSel.getDni() + ")"));
			document.add(new Paragraph("Mes/Año: " + mes + "/" + anio + "   |   Modalidad: " + (r.esSueldoFijo ? "Sueldo Fijo" : "Por Hora")));
			document.add(new Paragraph(" "));

			PdfPTable table = new PdfPTable(7);
			table.setWidthPercentage(100);
			table.addCell("Fecha");
			table.addCell("Turno");
			table.addCell("Entrada");
			table.addCell("Salida");
			table.addCell("Hs Comp.");
			table.addCell("Feriado");
			table.addCell("Observaciones");

			DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm");
			for (Horarios h : listaHorarios) {
				table.addCell(h.getFecha().toString());
				table.addCell(h.getTurno());
				table.addCell(h.getHoraEntrada() != null ? h.getHoraEntrada().format(fmt) : "-");
				table.addCell(h.getHoraSalida() != null ? h.getHoraSalida().format(fmt) : "-");

				double hsReales = 0.0;
				if (h.getHoraEntrada() != null && h.getHoraSalida() != null && h.getHoraSalida().isAfter(h.getHoraEntrada())) {
					hsReales = Duration.between(h.getHoraEntrada(), h.getHoraSalida()).toMinutes() / 60.0;
				}
				double hsComp = h.isFeriado() ? hsReales * 2.0 : hsReales;

				table.addCell(String.format("%.2f", hsComp));
				table.addCell(h.isFeriado() ? "Sí (x2 hs)" : "No");
				table.addCell(h.getObservaciones());
			}

			document.add(table);
			document.add(new Paragraph(" "));
			document.add(new Paragraph(String.format("Horas Normales: %.2f hs", r.horasNormales)));
			document.add(new Paragraph(String.format("Horas Feriado: %.2f hs reales -> %.2f hs computadas (x2)", r.horasFeriadoReales, r.horasFeriadoComputadas)));
			document.add(new Paragraph(String.format("Total de horas computadas: %.2f hs", r.totalHorasComputadas)));

			if (r.esSueldoFijo) {
				document.add(new Paragraph(String.format("Sueldo Fijo Base (hasta %.2f hs): $%,.2f", r.horasBase, r.sueldoFijoBase)));
				document.add(new Paragraph(String.format("Horas Extras: %.2f hs x $%,.2f = $%,.2f", r.horasExtras, r.valorHoraExtra, r.montoHorasExtras)));
			} else {
				document.add(new Paragraph(String.format("Valor por hora: $%,.2f", r.valorHora)));
			}

			document.add(new Paragraph(String.format("Sueldo Total: $%,.2f", r.sueldoTotal)));

			document.close();
			JOptionPane.showMessageDialog(this, "PDF generado correctamente: " + nombreArchivo);

		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Error al generar PDF: " + ex.getMessage());
		}
	}

	@SuppressWarnings("serial")
	private void cargarHorarios() {
		int mes, anio;
		try {
			mes = Integer.parseInt((String) cmbMes.getSelectedItem());
			anio = Integer.parseInt((String) cmbAnio.getSelectedItem());
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Mes o año inválidos.");
			return;
		}

		Empleado empleadoSel = obtenerEmpleadoSeleccionado();
		if (empleadoSel == null) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar un empleado.");
			return;
		}

		this.empleado = empleadoSel;
		lblEmpleado.setText("Empleado: " + empleadoSel.getNombre() + " " + empleadoSel.getApellido());
		actualizarCamposSegunModalidad(empleadoSel);

		HorarioControlador hc = new HorarioControlador();
		List<Horarios> horarios = hc.obtenerHorariosPorMes(empleadoSel.getId(), mes, anio);
		hc.cerrarConexion();

		modeloTabla = new DefaultTableModel(
				new Object[][] {},
				new String[] { "ID", "Fecha", "Turno", "Entrada", "Salida", "Feriado", "Observaciones" }) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

		for (Horarios h : horarios) {
			modeloTabla.addRow(new Object[] {
					h.getId(),
					h.getFecha().toString(),
					h.getTurno(),
					(h.getHoraEntrada() != null ? h.getHoraEntrada().format(formatter) : ""),
					(h.getHoraSalida() != null ? h.getHoraSalida().format(formatter) : ""),
					h.isFeriado() ? "SI" : "NO",
					h.getObservaciones()
			});
		}

		tablaHorarios.setModel(modeloTabla);
		ocultarColumnaId();

		if (modeloTabla.getRowCount() == 0) {
			JOptionPane.showMessageDialog(this, "No hay horarios cargados para el período seleccionado.");
		} else {
			verificarMalosHorarios();
		}
	}

	private void verificarMalosHorarios() {
		StringBuilder alertas = new StringBuilder();

		for (int i = 0; i < modeloTabla.getRowCount(); i++) {
			String fecha = modeloTabla.getValueAt(i, 1).toString();
			String turno = modeloTabla.getValueAt(i, 2).toString();
			String ent = modeloTabla.getValueAt(i, 3).toString().trim();
			String sal = modeloTabla.getValueAt(i, 4).toString().trim();

			if (!ent.isEmpty() && sal.isEmpty()) {
				alertas.append("• ").append(fecha).append(" (").append(turno).append("): Falta registrar la salida.\n");
			} else if (ent.isEmpty() && !sal.isEmpty()) {
				alertas.append("• ").append(fecha).append(" (").append(turno).append("): Tiene salida pero falta la entrada.\n");
			} else if (!ent.isEmpty() && !sal.isEmpty()) {
				try {
					LocalTime hEnt = LocalTime.parse(ent);
					LocalTime hSal = LocalTime.parse(sal);
					if (!hSal.isAfter(hEnt)) {
						alertas.append("• ").append(fecha).append(" (").append(turno)
								.append("): Horas invertidas (").append(ent).append(" a ").append(sal).append(").\n");
					}
				} catch (Exception ex) {
					alertas.append("• ").append(fecha).append(" (").append(turno).append("): Formato de hora inválido.\n");
				}
			}
		}

		if (alertas.length() > 0) {
			JOptionPane.showMessageDialog(
					this,
					"Se detectaron horarios con problemas (resaltados en rojo):\n\n" + alertas.toString(),
					"Notificación de Horarios",
					JOptionPane.WARNING_MESSAGE);
		}
	}

	private JTextField crearCampoHora(String valorInicial, Font fuente) {
		JTextField txt = new JTextField();
		txt.setFont(fuente);

		((AbstractDocument) txt.getDocument()).setDocumentFilter(new DocumentFilter() {
			@Override
			public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
					throws BadLocationException {
				if (string != null) {
					actualizarTexto(fb, offset, 0, string, attr);
				}
			}

			@Override
			public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
					throws BadLocationException {
				actualizarTexto(fb, offset, length, text != null ? text : "", attrs);
			}

			@Override
			public void remove(FilterBypass fb, int offset, int length) throws BadLocationException {
				actualizarTexto(fb, offset, length, "", null);
			}

			private void actualizarTexto(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
					throws BadLocationException {
				String actual = fb.getDocument().getText(0, fb.getDocument().getLength());
				String combinado = actual.substring(0, offset) + text + actual.substring(offset + length);
				String digitos = combinado.replaceAll("[^0-9]", "");
				if (digitos.length() > 4) {
					digitos = digitos.substring(0, 4);
				}

				String formateado = digitos.length() > 2
						? digitos.substring(0, 2) + ":" + digitos.substring(2)
						: digitos;

				fb.replace(0, fb.getDocument().getLength(), formateado, attrs);
			}
		});

		if (valorInicial != null && !valorInicial.trim().isEmpty()) {
			txt.setText(valorInicial.trim());
		}
		return txt;
	}

	private void mostrarVentanaEdicion(int fila) {
		JDialog dialogo = new JDialog((Frame) null, "Editar horario", true);
		dialogo.setSize(360, 510);
		dialogo.getContentPane().setLayout(null);
		dialogo.getContentPane().setBackground(new Color(200, 0, 0));
		dialogo.setResizable(false);

		Font fuente = new Font("Tahoma", Font.BOLD, 16);
		int y = 20;
		int espaciado = 40;

		JLabel lblFecha = new JLabel("Fecha (YYYY-MM-DD):");
		lblFecha.setForeground(Color.WHITE);
		lblFecha.setFont(fuente);
		lblFecha.setBounds(20, y, 300, 25);
		dialogo.getContentPane().add(lblFecha);

		JTextField txtFecha = new JTextField(modeloTabla.getValueAt(fila, 1).toString());
		txtFecha.setFont(fuente);
		txtFecha.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(txtFecha);

		JLabel lblTurno = new JLabel("Turno:");
		lblTurno.setForeground(Color.WHITE);
		lblTurno.setFont(fuente);
		lblTurno.setBounds(20, y += espaciado, 300, 25);
		dialogo.getContentPane().add(lblTurno);

		JComboBox<String> cmbTurnoEdicion = new JComboBox<>(new String[] { "Mañana", "Tarde" });
		cmbTurnoEdicion.setFont(fuente);
		cmbTurnoEdicion.setSelectedItem(modeloTabla.getValueAt(fila, 2).toString());
		cmbTurnoEdicion.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(cmbTurnoEdicion);

		JLabel lblEntrada = new JLabel("Entrada (HH:MM):");
		lblEntrada.setForeground(Color.WHITE);
		lblEntrada.setFont(fuente);
		lblEntrada.setBounds(20, y += espaciado, 300, 25);
		dialogo.getContentPane().add(lblEntrada);

		JTextField txtEntrada = crearCampoHora(modeloTabla.getValueAt(fila, 3).toString(), fuente);
		txtEntrada.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(txtEntrada);

		JLabel lblSalida = new JLabel("Salida (HH:MM):");
		lblSalida.setForeground(Color.WHITE);
		lblSalida.setFont(fuente);
		lblSalida.setBounds(20, y += espaciado, 300, 25);
		dialogo.getContentPane().add(lblSalida);

		JTextField txtSalida = crearCampoHora(modeloTabla.getValueAt(fila, 4).toString(), fuente);
		txtSalida.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(txtSalida);

		JLabel lblFeriado = new JLabel("Feriado:");
		lblFeriado.setForeground(Color.WHITE);
		lblFeriado.setFont(fuente);
		lblFeriado.setBounds(20, y += espaciado, 300, 25);
		dialogo.getContentPane().add(lblFeriado);

		JComboBox<String> cmbFeriado = new JComboBox<>(new String[] { "NO", "SI" });
		cmbFeriado.setFont(fuente);
		cmbFeriado.setSelectedItem(modeloTabla.getValueAt(fila, 5).toString().trim().toUpperCase());
		cmbFeriado.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(cmbFeriado);

		JLabel lblObs = new JLabel("Observaciones:");
		lblObs.setForeground(Color.WHITE);
		lblObs.setFont(fuente);
		lblObs.setBounds(20, y += espaciado, 300, 25);
		dialogo.getContentPane().add(lblObs);

		Object valObs = modeloTabla.getValueAt(fila, 6);
		JTextField txtObs = new JTextField(valObs != null ? valObs.toString() : "");
		txtObs.setFont(fuente);
		txtObs.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(txtObs);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(20, y += 40, 130, 35);
		btnGuardar.setFont(fuente);
		btnGuardar.setBackground(new Color(240, 240, 240));
		btnGuardar.setForeground(Color.BLACK);
		btnGuardar.setFocusPainted(false);
		btnGuardar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnGuardar.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		dialogo.getContentPane().add(btnGuardar);

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(190, y, 130, 35);
		btnCancelar.setFont(fuente);
		btnCancelar.setBackground(new Color(240, 240, 240));
		btnCancelar.setForeground(Color.BLACK);
		btnCancelar.setFocusPainted(false);
		btnCancelar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnCancelar.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		dialogo.getContentPane().add(btnCancelar);

		MouseAdapter hover = new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				JButton btn = (JButton) e.getSource();
				btn.setBackground(new Color(60, 63, 65));
				btn.setForeground(Color.WHITE);
			}

			public void mouseExited(MouseEvent e) {
				JButton btn = (JButton) e.getSource();
				btn.setBackground(new Color(240, 240, 240));
				btn.setForeground(Color.BLACK);
			}
		};

		btnGuardar.addMouseListener(hover);
		btnCancelar.addMouseListener(hover);

		btnGuardar.addActionListener(e -> {
			String fecha = txtFecha.getText().trim();
			String turno = cmbTurnoEdicion.getSelectedItem().toString();
			String entrada = txtEntrada.getText().trim();
			String salida = txtSalida.getText().trim();
			String feriadoTexto = cmbFeriado.getSelectedItem().toString();
			String obs = txtObs.getText().trim();

			if (!fecha.matches("\\d{4}-\\d{2}-\\d{2}")) {
				JOptionPane.showMessageDialog(dialogo, "La fecha debe ser formato AAAA-MM-DD.");
				return;
			}
			if ((!entrada.isEmpty() && !entrada.matches("\\d{2}:\\d{2}"))
					|| (!salida.isEmpty() && !salida.matches("\\d{2}:\\d{2}"))) {
				JOptionPane.showMessageDialog(dialogo, "La hora debe ser formato HH:MM (o dejar vacía).");
				return;
			}

			try {
				LocalDate.parse(fecha);
				LocalTime hEntrada = !entrada.isEmpty() ? LocalTime.parse(entrada) : null;
				LocalTime hSalida = !salida.isEmpty() ? LocalTime.parse(salida) : null;

				if (hEntrada != null && hSalida != null && !hSalida.isAfter(hEntrada)) {
					JOptionPane.showMessageDialog(dialogo,
							"La hora de salida debe ser posterior a la hora de entrada (horas invertidas).",
							"Error de horario",
							JOptionPane.ERROR_MESSAGE);
					return;
				}
			} catch (DateTimeParseException ex) {
				JOptionPane.showMessageDialog(dialogo, "Fecha u hora inválida.");
				return;
			}

			int horarioId = (int) modeloTabla.getValueAt(fila, 0);

			modeloTabla.setValueAt(fecha, fila, 1);
			modeloTabla.setValueAt(turno, fila, 2);
			modeloTabla.setValueAt(entrada, fila, 3);
			modeloTabla.setValueAt(salida, fila, 4);
			modeloTabla.setValueAt(feriadoTexto, fila, 5);
			modeloTabla.setValueAt(obs, fila, 6);

			actualizarHorarioEnBD(horarioId, fecha, turno, entrada, salida, feriadoTexto, obs);
			ConfiguracionBD.respaldoAutomaticoDiario();
			tablaHorarios.repaint();

			dialogo.dispose();
			JOptionPane.showMessageDialog(null, "Horario actualizado.");
		});

		btnCancelar.addActionListener(e -> dialogo.dispose());

		dialogo.setLocationRelativeTo(null);
		dialogo.setVisible(true);
	}

	public Empleado obtenerEmpleadoSeleccionado() {
		Empleado seleccionado = (Empleado) comboBox.getSelectedItem();
		if (seleccionado == null) return null;

		EmpleadoControlador ec = new EmpleadoControlador("Agencia.db");
		try {
			Empleado desdeBD = ec.buscarPorDni(seleccionado.getDni());
			return desdeBD != null ? desdeBD : seleccionado;
		} finally {
			ec.cerrarConexion();
		}
	}

	public void calcularYGenerarAguinaldoPDF(boolean primerSemestre) {
		Empleado empSel = obtenerEmpleadoSeleccionado();
		if (empSel == null) {
			JOptionPane.showMessageDialog(null, "Debe seleccionar un empleado.");
			return;
		}
		this.empleado = empSel;

		int desdeMes = primerSemestre ? 1 : 7;
		int hastaMes = primerSemestre ? 6 : 12;
		int anioSeleccionado = Integer.parseInt((String) cmbAnio.getSelectedItem());

		List<Sueldo> sueldosDelPeriodo = sueldoControlador
				.obtenerSueldosPorEmpleadoYPeriodo(empleado.getId(), desdeMes, hastaMes, anioSeleccionado);

		if (sueldosDelPeriodo.isEmpty()) {
			JOptionPane.showMessageDialog(null, "No hay sueldos registrados para este período.");
			return;
		}

		double mejorSueldo = sueldosDelPeriodo.stream()
				.mapToDouble(Sueldo::getSueldoTotal)
				.max()
				.orElse(0);

		double aguinaldo = mejorSueldo / 2;

		try {
			String nombreArchivo = "Aguinaldo_"
					+ (primerSemestre ? "Primer" : "Segundo")
					+ "_Semestre_" + anioSeleccionado + ".pdf";

			String ruta = obtenerRutaEscritorio() + "/Empleados Aguinaldos/"
					+ empleado.getNombre() + "_" + empleado.getApellido() + "/";
			Files.createDirectories(Paths.get(ruta));

			Document document = new Document();
			PdfWriter.getInstance(document, new FileOutputStream(ruta + nombreArchivo));
			document.open();

			document.add(new Paragraph("Aguinaldo - "
					+ (primerSemestre ? "Primer" : "Segundo") + " Semestre " + anioSeleccionado));
			document.add(new Paragraph("Empleado: "
					+ empleado.getNombre() + " " + empleado.getApellido()));
			document.add(new Paragraph(" "));

			PdfPTable tabla = new PdfPTable(2);
			tabla.addCell("Mes");
			tabla.addCell("Sueldo");

			for (Sueldo s : sueldosDelPeriodo) {
				tabla.addCell(String.valueOf(s.getMes()));
				tabla.addCell("$" + String.format("%.2f", s.getSueldoTotal()));
			}

			document.add(tabla);

			document.add(new Paragraph(" "));
			document.add(new Paragraph("Mejor sueldo: $" + String.format("%.2f", mejorSueldo)));
			document.add(new Paragraph("Aguinaldo calculado: $" + String.format("%.2f", aguinaldo)));

			document.close();

			JOptionPane.showMessageDialog(null, "PDF del aguinaldo generado correctamente.");
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Error al generar el PDF del aguinaldo.");
		}
	}

	private void actualizarHorarioEnBD(int horarioId, String fecha, String turno, String entrada, String salida,
			String feriadoTexto, String observaciones) {
		boolean feriado = feriadoTexto.equalsIgnoreCase("SI");
		HorarioControlador hc = new HorarioControlador();
		hc.actualizarHorario(horarioId, fecha, turno, entrada, salida, feriado, observaciones);
		hc.cerrarConexion();
	}

	public void cargarEmpleadosEnCombo(JComboBox<Empleado> comboBox, JTextField txtDni) {
		List<Empleado> empleados = empleadoControlador.obtenerTodosLosEmpleados();

		DefaultComboBoxModel<Empleado> modelo = new DefaultComboBoxModel<>();
		for (Empleado emp : empleados) modelo.addElement(emp);
		comboBox.setModel(modelo);

		comboBox.setRenderer(new DefaultListCellRenderer() {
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

		comboBox.addActionListener(e -> {
			Empleado sel = obtenerEmpleadoSeleccionado();
			if (sel != null) {
				this.empleado = sel;
				if (txtDni != null) txtDni.setText(sel.getDni());
				lblEmpleado.setText("Empleado: " + sel.getNombre() + " " + sel.getApellido());
				actualizarCamposSegunModalidad(sel);
			}
		});

		if (modelo.getSize() > 0) {
			comboBox.setSelectedIndex(0);
			Empleado sel = obtenerEmpleadoSeleccionado();
			if (sel != null) {
				this.empleado = sel;
				if (txtDni != null) txtDni.setText(sel.getDni());
				lblEmpleado.setText("Empleado: " + sel.getNombre() + " " + sel.getApellido());
				actualizarCamposSegunModalidad(sel);
			}
		}
	}

	public void recargarEmpleados() {
		Empleado anterior = (Empleado) comboBox.getSelectedItem();
		String dniAnterior = anterior != null ? anterior.getDni() : null;

		cargarEmpleadosEnCombo(comboBox, txtDni);

		if (dniAnterior != null) {
			for (int i = 0; i < comboBox.getItemCount(); i++) {
				Empleado item = comboBox.getItemAt(i);
				if (item != null && dniAnterior.equals(item.getDni())) {
					comboBox.setSelectedIndex(i);
					break;
				}
			}
		}
	}

	public static String obtenerRutaEscritorio() {
		File escritorio = FileSystemView.getFileSystemView().getHomeDirectory();
		return escritorio.getAbsolutePath();
	}

	private void mostrarVentanaAgregarDia() {
		Empleado empSel = obtenerEmpleadoSeleccionado();
		if (empSel == null) {
			JOptionPane.showMessageDialog(this, "Debe seleccionar un empleado.");
			return;
		}

		JDialog dialogo = new JDialog((Frame) null, "Agregar Día Manual", true);
		dialogo.setSize(360, 510);
		dialogo.getContentPane().setLayout(null);
		dialogo.getContentPane().setBackground(new Color(200, 0, 0));
		dialogo.setResizable(false);

		Font fuente = new Font("Tahoma", Font.BOLD, 16);
		int y = 20;
		int espaciado = 40;

		JLabel lblFecha = new JLabel("Fecha (YYYY-MM-DD):");
		lblFecha.setForeground(Color.WHITE);
		lblFecha.setFont(fuente);
		lblFecha.setBounds(20, y, 300, 25);
		dialogo.getContentPane().add(lblFecha);

		JTextField txtFecha = new JTextField(LocalDate.now().toString());
		txtFecha.setFont(fuente);
		txtFecha.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(txtFecha);

		JLabel lblTurno = new JLabel("Turno:");
		lblTurno.setForeground(Color.WHITE);
		lblTurno.setFont(fuente);
		lblTurno.setBounds(20, y += espaciado, 300, 25);
		dialogo.getContentPane().add(lblTurno);

		JComboBox<String> cmbTurnoManual = new JComboBox<>(new String[] { "Mañana", "Tarde" });
		cmbTurnoManual.setFont(fuente);
		cmbTurnoManual.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(cmbTurnoManual);

		JLabel lblEntrada = new JLabel("Entrada (HH:MM - opcional):");
		lblEntrada.setForeground(Color.WHITE);
		lblEntrada.setFont(fuente);
		lblEntrada.setBounds(20, y += espaciado, 300, 25);
		dialogo.getContentPane().add(lblEntrada);

		JTextField txtEntrada = crearCampoHora("", fuente);
		txtEntrada.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(txtEntrada);

		JLabel lblSalida = new JLabel("Salida (HH:MM - opcional):");
		lblSalida.setForeground(Color.WHITE);
		lblSalida.setFont(fuente);
		lblSalida.setBounds(20, y += espaciado, 300, 25);
		dialogo.getContentPane().add(lblSalida);

		JTextField txtSalida = crearCampoHora("", fuente);
		txtSalida.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(txtSalida);

		JLabel lblFeriado = new JLabel("Feriado:");
		lblFeriado.setForeground(Color.WHITE);
		lblFeriado.setFont(fuente);
		lblFeriado.setBounds(20, y += espaciado, 300, 25);
		dialogo.getContentPane().add(lblFeriado);

		JComboBox<String> cmbFeriado = new JComboBox<>(new String[] { "NO", "SI" });
		cmbFeriado.setFont(fuente);
		cmbFeriado.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(cmbFeriado);

		JLabel lblObs = new JLabel("Observaciones:");
		lblObs.setForeground(Color.WHITE);
		lblObs.setFont(fuente);
		lblObs.setBounds(20, y += espaciado, 300, 25);
		dialogo.getContentPane().add(lblObs);

		JTextField txtObs = new JTextField();
		txtObs.setFont(fuente);
		txtObs.setBounds(20, y += 25, 300, 25);
		dialogo.getContentPane().add(txtObs);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(20, y += 40, 130, 35);
		btnGuardar.setFont(fuente);
		btnGuardar.setBackground(new Color(240, 240, 240));
		btnGuardar.setForeground(Color.BLACK);
		btnGuardar.setFocusPainted(false);
		btnGuardar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnGuardar.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		dialogo.getContentPane().add(btnGuardar);

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(190, y, 130, 35);
		btnCancelar.setFont(fuente);
		btnCancelar.setBackground(new Color(240, 240, 240));
		btnCancelar.setForeground(Color.BLACK);
		btnCancelar.setFocusPainted(false);
		btnCancelar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnCancelar.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		dialogo.getContentPane().add(btnCancelar);

		MouseAdapter hover = new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				JButton btn = (JButton) e.getSource();
				btn.setBackground(new Color(60, 63, 65));
				btn.setForeground(Color.WHITE);
			}

			public void mouseExited(MouseEvent e) {
				JButton btn = (JButton) e.getSource();
				btn.setBackground(new Color(240, 240, 240));
				btn.setForeground(Color.BLACK);
			}
		};

		btnGuardar.addMouseListener(hover);
		btnCancelar.addMouseListener(hover);

		btnGuardar.addActionListener(e -> {
			String fechaStr = txtFecha.getText().trim();
			String turno = cmbTurnoManual.getSelectedItem().toString();
			String entradaStr = txtEntrada.getText().trim();
			String salidaStr = txtSalida.getText().trim();
			String feriadoStr = cmbFeriado.getSelectedItem().toString();
			String obs = txtObs.getText().trim();

			if (!fechaStr.matches("\\d{4}-\\d{2}-\\d{2}")) {
				JOptionPane.showMessageDialog(dialogo, "La fecha debe ser formato AAAA-MM-DD.");
				return;
			}
			if ((!entradaStr.isEmpty() && !entradaStr.matches("\\d{2}:\\d{2}"))
					|| (!salidaStr.isEmpty() && !salidaStr.matches("\\d{2}:\\d{2}"))) {
				JOptionPane.showMessageDialog(dialogo, "La hora debe ser formato HH:MM (o dejar vacía).");
				return;
			}

			try {
				LocalDate fecha = LocalDate.parse(fechaStr);
				LocalTime entrada = entradaStr.isEmpty() ? null : LocalTime.parse(entradaStr);
				LocalTime salida = salidaStr.isEmpty() ? null : LocalTime.parse(salidaStr);

				if (entrada != null && salida != null && !salida.isAfter(entrada)) {
					JOptionPane.showMessageDialog(dialogo,
							"La hora de salida debe ser posterior a la hora de entrada (horas invertidas).",
							"Error de horario",
							JOptionPane.ERROR_MESSAGE);
					return;
				}

				Horarios nuevo = new Horarios(empSel.getId(), fecha, turno, entrada, salida, feriadoStr.equals("SI"), obs);
				HorarioControlador hc = new HorarioControlador();
				boolean ok = hc.registrarHorario(nuevo);
				hc.cerrarConexion();

				if (ok) {
					ConfiguracionBD.respaldoAutomaticoDiario();
					dialogo.dispose();
					cargarHorarios();
					JOptionPane.showMessageDialog(this, "Día agregado correctamente.");
				} else {
					JOptionPane.showMessageDialog(dialogo, "Error al guardar el día.");
				}
			} catch (DateTimeParseException ex) {
				JOptionPane.showMessageDialog(dialogo, "Formato de fecha u hora inválido (use HH:MM).");
			}
		});

		btnCancelar.addActionListener(e -> dialogo.dispose());
		dialogo.setLocationRelativeTo(this);
		dialogo.setVisible(true);
	}
}