package GUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import Controlador.ConfiguracionBD;
import Controlador.HorarioControlador;
import Modelo.Empleado;
import Modelo.Horarios;

public class PantallaEmpleado extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tablaHorarios;
	private JComboBox<String> cmbMes, cmbAnio, cmbTurno;
	private JButton btnRegistrarEntrada, btnRegistrarSalida, btnObservacion;
	private HorarioControlador horarioControlador = new HorarioControlador();

	@SuppressWarnings("serial")
	public PantallaEmpleado(Empleado empleado) {

		setIconImage(Toolkit.getDefaultToolkit().getImage(PantallaEmpleado.class.getResource("/imgenes/logo2.png")));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 808, 732);
		setResizable(false);
		setLocationRelativeTo(null);

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				horarioControlador.cerrarConexion();
				ConfiguracionBD.respaldoAutomaticoDiario();
				Inicio inicio = new Inicio();
				inicio.setVisible(true);
			}
		});

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		PanelFondoPatron panel = new PanelFondoPatron();
		panel.setBounds(0, 0, 805, 705);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblTitulo = new JLabelConContorno("GESTION DE HORARIOS");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblTitulo.setForeground(new Color(230, 230, 230));
		lblTitulo.setBounds(357, 44, 404, 40);
		panel.add(lblTitulo);

		JLabel lblMes = new JLabel("MES:");
		lblMes.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblMes.setForeground(new Color(230, 230, 230));
		lblMes.setBounds(93, 217, 60, 30);
		panel.add(lblMes);

		cmbMes = new JComboBox<>(
				new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" });
		cmbMes.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cmbMes.setBounds(143, 220, 70, 30);
		panel.add(cmbMes);

		JLabel lblAnio = new JLabel("AÑO:");
		lblAnio.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblAnio.setForeground(new Color(230, 230, 230));
		lblAnio.setBounds(77, 276, 60, 30);
		panel.add(lblAnio);

		int anioInicio = 2024;
		int anioFin = LocalDate.now().getYear() + 1;
		List<String> listaAnios = new ArrayList<>();
		for (int a = anioInicio; a <= anioFin; a++) {
			listaAnios.add(String.valueOf(a));
		}
		cmbAnio = new JComboBox<>(listaAnios.toArray(new String[0]));
		cmbAnio.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cmbAnio.setBounds(134, 276, 90, 30);
		panel.add(cmbAnio);

		JButton btnVerHoras = new JButton("Ver horarios");
		btnVerHoras.setIcon(new ImageIcon(PantallaEmpleado.class.getResource("/imgenes/icono de buscar.png")));
		btnVerHoras.setBackground(new Color(240, 240, 240));
		btnVerHoras.setForeground(Color.BLACK);
		btnVerHoras.setFocusPainted(false);
		btnVerHoras.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		btnVerHoras.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnVerHoras.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnVerHoras.setBounds(93, 317, 167, 30);
		btnVerHoras.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnVerHoras.setBackground(new Color(60, 63, 65));
				btnVerHoras.setForeground(Color.WHITE);
			}
			public void mouseExited(MouseEvent e) {
				btnVerHoras.setBackground(new Color(240, 240, 240));
				btnVerHoras.setForeground(Color.BLACK);
			}
		});
		panel.add(btnVerHoras);

		JLabel lblTurno = new JLabel("TURNO:");
		lblTurno.setBounds(140, 380, 115, 30);
		lblTurno.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTurno.setForeground(new Color(230, 230, 230));
		panel.add(lblTurno);

		cmbTurno = new JComboBox<>(new String[] { "Mañana", "Tarde" });
		cmbTurno.setBounds(67, 411, 220, 30);
		cmbTurno.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		panel.add(cmbTurno);

		JLabel lblHoraEntrada = new JLabel("ENTRADA:");
		lblHoraEntrada.setBounds(67, 455, 220, 25);
		lblHoraEntrada.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblHoraEntrada.setForeground(new Color(230, 230, 230));
		panel.add(lblHoraEntrada);

		btnRegistrarEntrada = new JButton("Registrar Entrada");
		btnRegistrarEntrada.setIcon(new ImageIcon(PantallaEmpleado.class.getResource("/imgenes/icono de siguiente.png")));
		btnRegistrarEntrada.setBackground(new Color(240, 240, 240));
		btnRegistrarEntrada.setForeground(Color.BLACK);
		btnRegistrarEntrada.setFocusPainted(false);
		btnRegistrarEntrada.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		btnRegistrarEntrada.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnRegistrarEntrada.setBounds(67, 483, 220, 30);
		btnRegistrarEntrada.setFont(new Font("Segoe UI", Font.BOLD, 16));
		btnRegistrarEntrada.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnRegistrarEntrada.setBackground(new Color(60, 63, 65));
				btnRegistrarEntrada.setForeground(Color.WHITE);
			}
			public void mouseExited(MouseEvent e) {
				btnRegistrarEntrada.setBackground(new Color(240, 240, 240));
				btnRegistrarEntrada.setForeground(Color.BLACK);
			}
		});
		panel.add(btnRegistrarEntrada);

		JLabel lblHoraSalida = new JLabel("SALIDA:");
		lblHoraSalida.setBounds(67, 525, 220, 25);
		lblHoraSalida.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblHoraSalida.setForeground(new Color(230, 230, 230));
		panel.add(lblHoraSalida);

		btnRegistrarSalida = new JButton("Registrar Salida");
		btnRegistrarSalida.setIcon(new ImageIcon(PantallaEmpleado.class.getResource("/imgenes/icono de volver.png")));
		btnRegistrarSalida.setBackground(new Color(240, 240, 240));
		btnRegistrarSalida.setForeground(Color.BLACK);
		btnRegistrarSalida.setFocusPainted(false);
		btnRegistrarSalida.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		btnRegistrarSalida.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnRegistrarSalida.setBounds(67, 553, 220, 30);
		btnRegistrarSalida.setFont(new Font("Segoe UI", Font.BOLD, 16));
		btnRegistrarSalida.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnRegistrarSalida.setBackground(new Color(60, 63, 65));
				btnRegistrarSalida.setForeground(Color.WHITE);
			}
			public void mouseExited(MouseEvent e) {
				btnRegistrarSalida.setBackground(new Color(240, 240, 240));
				btnRegistrarSalida.setForeground(Color.BLACK);
			}
		});
		panel.add(btnRegistrarSalida);

		btnObservacion = new JButton("Agregar Observación");
		btnObservacion.setIcon(new ImageIcon(PantallaEmpleado.class.getResource("/imgenes/icono modificar.png")));
		btnObservacion.setBackground(new Color(240, 240, 240));
		btnObservacion.setForeground(Color.BLACK);
		btnObservacion.setFocusPainted(false);
		btnObservacion.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		btnObservacion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnObservacion.setBounds(67, 608, 220, 35);
		btnObservacion.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnObservacion.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btnObservacion.setBackground(new Color(60, 63, 65));
				btnObservacion.setForeground(Color.WHITE);
			}
			public void mouseExited(MouseEvent e) {
				btnObservacion.setBackground(new Color(240, 240, 240));
				btnObservacion.setForeground(Color.BLACK);
			}
		});
		panel.add(btnObservacion);

		JLabel lblTablaHoraios = new JLabel("Tabla de Horarios");
		lblTablaHoraios.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTablaHoraios.setForeground(new Color(230, 230, 230));
		lblTablaHoraios.setBounds(447, 131, 300, 30);
		panel.add(lblTablaHoraios);

		tablaHorarios = new JTable();
		tablaHorarios.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "ID", "Fecha", "Turno", "Entrada", "Salida", "Observaciones" }) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		});

		tablaHorarios.getColumnModel().getColumn(0).setMinWidth(0);
		tablaHorarios.getColumnModel().getColumn(0).setMaxWidth(0);
		tablaHorarios.getColumnModel().getColumn(0).setWidth(0);
		tablaHorarios.getColumnModel().getColumn(0).setPreferredWidth(0);

		tablaHorarios.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		tablaHorarios.setRowHeight(30);
		tablaHorarios.setShowVerticalLines(false);
		tablaHorarios.setGridColor(Color.LIGHT_GRAY);
		tablaHorarios.setSelectionBackground(new Color(184, 207, 229));
		tablaHorarios.setSelectionForeground(Color.BLACK);

		DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
					boolean hasFocus, int row, int column) {
				Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				setHorizontalAlignment(SwingConstants.CENTER);
				if (!isSelected) {
					c.setBackground(row % 2 == 0 ? new Color(245, 245, 245) : new Color(230, 230, 230));
				}
				return c;
			}
		};
		for (int i = 0; i < tablaHorarios.getColumnCount(); i++) {
			tablaHorarios.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
		}

		tablaHorarios.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					int fila = tablaHorarios.rowAtPoint(e.getPoint());
					int col = tablaHorarios.columnAtPoint(e.getPoint());
					if (fila != -1 && col == 5) {
						String fecha = tablaHorarios.getValueAt(fila, 1).toString();
						String turno = tablaHorarios.getValueAt(fila, 2).toString();
						Object obsObj = tablaHorarios.getValueAt(fila, 5);
						String obs = obsObj != null && !obsObj.toString().trim().isEmpty()
								? obsObj.toString().trim()
								: "Sin observaciones registradas para este día.";
						mostrarDetalleObservacion(fecha, turno, obs);
					}
				}
			}
		});

		JTableHeader header = tablaHorarios.getTableHeader();
		header.setFont(new Font("Segoe UI", Font.BOLD, 13));
		header.setBackground(new Color(200, 0, 0));
		header.setForeground(Color.WHITE);
		header.setReorderingAllowed(false);
		header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.WHITE));

		JScrollPane scrollPane = new JScrollPane(tablaHorarios);
		scrollPane.setBounds(346, 160, 415, 495);
		scrollPane.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 60), 1));
		panel.add(scrollPane);

		JLabel lblLogoGrande = new JLabel(new ImageIcon(PantallaEmpleado.class.getResource("/imgenes/logo1.png")));
		lblLogoGrande.setBounds(10, 0, 250, 190);
		panel.add(lblLogoGrande);

		LocalTime ahora2 = LocalTime.now();
		cmbTurno.setSelectedItem(ahora2.isBefore(LocalTime.of(15, 0)) ? "Mañana" : "Tarde");

		LocalDate ahora = LocalDate.now();
		String mesActual = String.format("%02d", ahora.getMonthValue());
		String anioActual = String.valueOf(ahora.getYear());
		cmbMes.setSelectedItem(mesActual);
		cmbAnio.setSelectedItem(anioActual);

		cargarHorarios(empleado, mesActual, anioActual);

		btnVerHoras.addActionListener(e -> {
			String mes = cmbMes.getSelectedItem().toString();
			String anio = cmbAnio.getSelectedItem().toString();
			cargarHorarios(empleado, mes, anio);
		});

		btnRegistrarEntrada.addActionListener(e -> {
			String turno = cmbTurno.getSelectedItem().toString();
			LocalTime horaActual = LocalTime.now().withSecond(0).withNano(0);
			LocalDate hoy = LocalDate.now();
			DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
			String horaFormateadaStr = horaActual.format(formatoHora);
			String fechaStr = hoy.toString();

			if (horarioControlador.yaTieneEntrada(empleado.getId(), fechaStr, turno)) {
				JOptionPane.showMessageDialog(null, "Ya registraste una entrada para el turno " + turno + " hoy.");
				return;
			}

			boolean ok = horarioControlador.registrarEntrada(empleado.getId(), fechaStr, turno, horaFormateadaStr);
			if (ok) {
				ConfiguracionBD.respaldoAutomaticoDiario();
				JOptionPane.showMessageDialog(null, "Entrada registrada.");
				cargarHorarios(empleado, cmbMes.getSelectedItem().toString(), cmbAnio.getSelectedItem().toString());
			} else {
				JOptionPane.showMessageDialog(null, "Error al registrar entrada.");
			}
		});

		btnRegistrarSalida.addActionListener(e -> {
			String turno = cmbTurno.getSelectedItem().toString();
			LocalTime horaActual = LocalTime.now().withSecond(0).withNano(0);
			LocalDate hoy = LocalDate.now();
			String fechaStr = hoy.toString();

			if (horarioControlador.yaTieneSalida(empleado.getId(), fechaStr, turno)) {
				JOptionPane.showMessageDialog(null, "Ya registraste una salida para el turno " + turno + " hoy.");
				return;
			}

			if (!horarioControlador.tieneEntradaSinSalida(empleado.getId(), fechaStr, turno)) {
				JOptionPane.showMessageDialog(null, "No tenés registrada una entrada para el turno " + turno + ".");
				return;
			}
			LocalTime horaEntrada = horarioControlador.obtenerHoraEntrada(empleado.getId(), fechaStr, turno);
			if (horaEntrada != null && !horaActual.isAfter(horaEntrada)) {
				JOptionPane.showMessageDialog(
						this,
						"No se puede registrar la salida (" + horaActual + ") porque es anterior o igual a la entrada (" + horaEntrada + ").",
						"Horario inválido",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			boolean ok = horarioControlador.registrarSalida(empleado.getId(), hoy, turno, horaActual);
			if (ok) {
				ConfiguracionBD.respaldoAutomaticoDiario();
				JOptionPane.showMessageDialog(null, "Salida registrada.");
				cargarHorarios(empleado, cmbMes.getSelectedItem().toString(), cmbAnio.getSelectedItem().toString());
			} else {
				JOptionPane.showMessageDialog(null, "Error al registrar salida.");
			}
		});

		btnObservacion.addActionListener(e -> {
			int fila = tablaHorarios.getSelectedRow();
			if (fila == -1) {
				JOptionPane.showMessageDialog(this, "Seleccioná un día de la tabla para agregar o editar una observación.");
				return;
			}

			DefaultTableModel modelo = (DefaultTableModel) tablaHorarios.getModel();
			int horarioId = (int) modelo.getValueAt(fila, 0);
			String fecha = modelo.getValueAt(fila, 1).toString();
			String turno = modelo.getValueAt(fila, 2).toString();
			Object obsActualObj = modelo.getValueAt(fila, 5);
			String obsActual = obsActualObj != null ? obsActualObj.toString() : "";

			abrirDialogoEditarObservacion(modelo, fila, horarioId, fecha, turno, obsActual);
		});
	}

	private void abrirDialogoEditarObservacion(DefaultTableModel modelo, int fila, int horarioId, String fecha,
			String turno, String obsActual) {
		JDialog dlg = new JDialog(this, "Observación del Horario", true);
		dlg.setSize(460, 320);
		dlg.setLayout(new BorderLayout());
		dlg.setResizable(false);

		JPanel header = new JPanel(new BorderLayout(0, 4));
		header.setBackground(new Color(180, 0, 10));
		header.setBorder(new EmptyBorder(14, 18, 14, 18));

		JLabel lblTit = new JLabel("Observación — " + fecha + " (" + turno + ")");
		lblTit.setForeground(Color.WHITE);
		lblTit.setFont(new Font("Tahoma", Font.BOLD, 17));
		header.add(lblTit, BorderLayout.NORTH);

		JLabel lblSub = new JLabel("Escribí o modificá el detalle del día:");
		lblSub.setForeground(new Color(255, 230, 150));
		lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		header.add(lblSub, BorderLayout.SOUTH);

		dlg.add(header, BorderLayout.NORTH);

		JTextArea txtArea = new JTextArea(obsActual);
		txtArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		txtArea.setLineWrap(true);
		txtArea.setWrapStyleWord(true);
		txtArea.setBorder(new EmptyBorder(10, 12, 10, 12));

		JScrollPane scroll = new JScrollPane(txtArea);
		scroll.setBorder(BorderFactory.createCompoundBorder(
				new EmptyBorder(12, 16, 8, 16),
				BorderFactory.createLineBorder(new Color(180, 180, 180), 1)));
		dlg.add(scroll, BorderLayout.CENTER);

		JPanel panelBot = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
		panelBot.setBackground(Color.WHITE);

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnCancelar.setPreferredSize(new Dimension(115, 36));
		btnCancelar.setFocusPainted(false);
		btnCancelar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnCancelar.addActionListener(ev -> dlg.dispose());

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnGuardar.setBackground(new Color(180, 0, 10));
		btnGuardar.setForeground(Color.WHITE);
		btnGuardar.setPreferredSize(new Dimension(125, 36));
		btnGuardar.setFocusPainted(false);
		btnGuardar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

		btnGuardar.addActionListener(ev -> {
			String nuevaObs = txtArea.getText().trim();
			boolean ok = horarioControlador.actualizarObservacion(horarioId, nuevaObs);
			if (ok) {
				ConfiguracionBD.respaldoAutomaticoDiario();
				modelo.setValueAt(nuevaObs, fila, 5);
				dlg.dispose();
				JOptionPane.showMessageDialog(this, "Observación guardada.");
			} else {
				JOptionPane.showMessageDialog(dlg, "Error al guardar la observación.");
			}
		});

		panelBot.add(btnCancelar);
		panelBot.add(btnGuardar);
		dlg.add(panelBot, BorderLayout.SOUTH);

		dlg.setLocationRelativeTo(this);
		dlg.setVisible(true);
	}

	private void mostrarDetalleObservacion(String fecha, String turno, String observacion) {
		JDialog dlg = new JDialog(this, "Detalle de Observación", true);
		dlg.setSize(440, 290);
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

	private void cargarHorarios(Empleado empleado, String mes, String anio) {
		DefaultTableModel modelo = (DefaultTableModel) tablaHorarios.getModel();
		modelo.setRowCount(0);

		int mesInt = Integer.parseInt(mes);
		int anioInt = Integer.parseInt(anio);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

		List<Horarios> lista = horarioControlador.obtenerHorariosPorMes(empleado.getId(), mesInt, anioInt);

		for (Horarios h : lista) {
			modelo.addRow(new Object[] {
				h.getId(),
				h.getFecha().toString(),
				h.getTurno(),
				h.getHoraEntrada() != null ? h.getHoraEntrada().format(formatter) : "",
				h.getHoraSalida() != null ? h.getHoraSalida().format(formatter) : "",
				h.getObservaciones()
			});
		}
	}
}