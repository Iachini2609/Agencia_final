package GUI;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import Controlador.ConfiguracionBD;

public class PantallaAdmin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private RegistrarEmpleado panelRegistrar;
	private GestionEmpleado panelGestion;
	private EditarEmpleado panelEditar;
	private CardLayout cardLayout;
	private JPanel panelTarjetas;

	private JButton btnGestion;
	private JButton btnRegistrar;
	private JButton btnEditar;
	private JButton botonActivo;

	private final Color COLOR_SIDEBAR = new Color(175, 0, 10);
	private final Color COLOR_BTN_NORMAL = new Color(240, 240, 240);
	private final Color COLOR_BTN_HOVER = new Color(215, 215, 215);
	private final Color COLOR_BTN_ACTIVO = Color.WHITE;

	public PantallaAdmin() {
		setTitle("Panel de Administración - Agencia");
		setIconImage(Toolkit.getDefaultToolkit().getImage(PantallaAdmin.class.getResource("/imgenes/logo2.png")));
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setUndecorated(true);

		java.awt.Rectangle pantallaUtil = java.awt.GraphicsEnvironment
				.getLocalGraphicsEnvironment().getMaximumWindowBounds();
		setBounds(pantallaUtil);
		setResizable(false);

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				ConfiguracionBD.respaldoAutomaticoDiario();
				Inicio inicio = new Inicio();
				inicio.setVisible(true);
			}
		});

		contentPane = new JPanel(new BorderLayout());
		contentPane.setBackground(Color.RED);
		setContentPane(contentPane);

		// ================== BARRA SUPERIOR (MINIMIZAR Y CERRAR) ==================
		JPanel barraSuperior = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 3));
		barraSuperior.setBackground(new Color(130, 0, 8));

		JButton btnMin = new JButton("—");
		btnMin.setForeground(Color.WHITE);
		btnMin.setBackground(new Color(160, 0, 10));
		btnMin.setFocusPainted(false);
		btnMin.setBorder(BorderFactory.createEmptyBorder(3, 12, 3, 12));
		btnMin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnMin.addActionListener(e -> setState(JFrame.ICONIFIED));

		JButton btnCerrar = new JButton("✕");
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setBackground(new Color(160, 0, 10));
		btnCerrar.setFocusPainted(false);
		btnCerrar.setBorder(BorderFactory.createEmptyBorder(3, 12, 3, 12));
		btnCerrar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnCerrar.addActionListener(e -> dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING)));

		barraSuperior.add(btnMin);
		barraSuperior.add(btnCerrar);
		contentPane.add(barraSuperior, BorderLayout.NORTH);

		// ================== MENÚ LATERAL IZQUIERDO ==================
		JPanel panelMenu = new JPanel(new BorderLayout());
		panelMenu.setPreferredSize(new Dimension(270, 0));
		panelMenu.setBackground(COLOR_SIDEBAR);
		panelMenu.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 3, new Color(120, 0, 5)));
		contentPane.add(panelMenu, BorderLayout.WEST);

		JPanel menuSuperior = new JPanel();
		menuSuperior.setLayout(new BoxLayout(menuSuperior, BoxLayout.Y_AXIS));
		menuSuperior.setBackground(COLOR_SIDEBAR);
		menuSuperior.setBorder(new EmptyBorder(18, 20, 10, 20));

		ImageIcon originalIcon = new ImageIcon(Inicio.class.getResource("/imgenes/logo hd.png"));
		Image scaledImage = originalIcon.getImage().getScaledInstance(190, 190, Image.SCALE_SMOOTH);
		JLabel lblLogo = new JLabel(new ImageIcon(scaledImage));
		lblLogo.setAlignmentX(CENTER_ALIGNMENT);
		menuSuperior.add(lblLogo);

		menuSuperior.add(Box.createVerticalStrut(6));

		JLabel lblSubtitulo = new JLabel("ADMINISTRADOR");
		lblSubtitulo.setForeground(new Color(255, 225, 225));
		lblSubtitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
		lblSubtitulo.setAlignmentX(CENTER_ALIGNMENT);
		menuSuperior.add(lblSubtitulo);

		menuSuperior.add(Box.createVerticalStrut(14));

		JSeparator sepSup = new JSeparator();
		sepSup.setForeground(new Color(255, 180, 180));
		sepSup.setMaximumSize(new Dimension(230, 2));
		menuSuperior.add(sepSup);

		menuSuperior.add(Box.createVerticalStrut(20));

		btnGestion = crearBotonMenu("Gestión Empleado", "/imgenes/icono empleado.png");
		btnRegistrar = crearBotonMenu("Registrar Empleado", "/imgenes/icono de crear cuenta.png");
		btnEditar = crearBotonMenu("Editar Empleado", "/imgenes/icono de registrarse.png");

		menuSuperior.add(btnGestion);
		menuSuperior.add(Box.createVerticalStrut(12));
		menuSuperior.add(btnRegistrar);
		menuSuperior.add(Box.createVerticalStrut(12));
		menuSuperior.add(btnEditar);

		panelMenu.add(menuSuperior, BorderLayout.NORTH);

		JPanel menuInferior = new JPanel();
		menuInferior.setLayout(new BoxLayout(menuInferior, BoxLayout.Y_AXIS));
		menuInferior.setBackground(COLOR_SIDEBAR);
		menuInferior.setBorder(new EmptyBorder(10, 20, 24, 20));

		JSeparator sepInf = new JSeparator();
		sepInf.setForeground(new Color(255, 180, 180));
		sepInf.setMaximumSize(new Dimension(230, 2));
		menuInferior.add(sepInf);

		menuInferior.add(Box.createVerticalStrut(16));

		JButton btnCrearAdmin = crearBotonMenu("Crear Admin", "/imgenes/Icono de Masculino.png");
		JButton btnCerrarSesion = crearBotonMenu("Cerrar Sesión", "/imgenes/icono de volver.png");

		menuInferior.add(btnCrearAdmin);
		menuInferior.add(Box.createVerticalStrut(12));
		menuInferior.add(btnCerrarSesion);

		panelMenu.add(menuInferior, BorderLayout.SOUTH);

		// ================== ÁREA DE CONTENIDO DERECHA ==================
		cardLayout = new CardLayout();
		panelTarjetas = new JPanel(cardLayout);
		panelTarjetas.setBackground(Color.RED);
		contentPane.add(panelTarjetas, BorderLayout.CENTER);

		panelRegistrar = new RegistrarEmpleado();
		panelGestion = new GestionEmpleado();
		panelEditar = new EditarEmpleado();

		panelTarjetas.add(panelRegistrar, "REGISTRAR");
		panelTarjetas.add(panelGestion, "GESTION");
		panelTarjetas.add(panelEditar, "EDITAR");

		btnGestion.addActionListener(e -> {
			panelGestion.recargarEmpleados();
			cardLayout.show(panelTarjetas, "GESTION");
			marcarBotonActivo(btnGestion);
		});

		btnRegistrar.addActionListener(e -> {
			cardLayout.show(panelTarjetas, "REGISTRAR");
			marcarBotonActivo(btnRegistrar);
		});

		btnEditar.addActionListener(e -> {
			panelEditar.cargarEmpleadosEnCombo();
			cardLayout.show(panelTarjetas, "EDITAR");
			marcarBotonActivo(btnEditar);
		});

		btnCrearAdmin.addActionListener(e -> {
			CrearAdminDialog dialog = new CrearAdminDialog(this);
			dialog.setVisible(true);
		});

		btnCerrarSesion.addActionListener(e -> {
			ConfiguracionBD.respaldoAutomaticoDiario();
			dispose();
			Inicio inicio = new Inicio();
			inicio.setVisible(true);
		});

		cardLayout.show(panelTarjetas, "GESTION");
		marcarBotonActivo(btnGestion);
	}

	private JPanel envolverCentrado(JPanel interno, int ancho, int alto) {
		interno.setPreferredSize(new Dimension(ancho, alto));
		JPanel contenedor = new JPanel(new GridBagLayout());
		contenedor.setBackground(Color.RED);
		contenedor.add(interno);
		return contenedor;
	}

	private JButton crearBotonMenu(String texto, String rutaIcono) {
		JButton btn = new JButton(texto);
		btn.setIcon(new ImageIcon(PantallaAdmin.class.getResource(rutaIcono)));
		btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btn.setHorizontalAlignment(SwingConstants.LEFT);
		btn.setIconTextGap(12);
		btn.setAlignmentX(CENTER_ALIGNMENT);
		btn.setPreferredSize(new Dimension(230, 44));
		btn.setMaximumSize(new Dimension(230, 44));
		btn.setBackground(COLOR_BTN_NORMAL);
		btn.setForeground(Color.BLACK);
		btn.setFocusPainted(false);
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(new Color(90, 0, 5), 2),
				BorderFactory.createEmptyBorder(0, 12, 0, 10)));

		btn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				if (btn != botonActivo) {
					btn.setBackground(COLOR_BTN_HOVER);
				}
			}

			@Override
			public void mouseExited(MouseEvent e) {
				if (btn != botonActivo) {
					btn.setBackground(COLOR_BTN_NORMAL);
				}
			}
		});

		return btn;
	}

	private void marcarBotonActivo(JButton seleccionado) {
		if (botonActivo != null) {
			botonActivo.setBackground(COLOR_BTN_NORMAL);
			botonActivo.setBorder(BorderFactory.createCompoundBorder(
					BorderFactory.createLineBorder(new Color(90, 0, 5), 2),
					BorderFactory.createEmptyBorder(0, 12, 0, 10)));
		}
		botonActivo = seleccionado;
		botonActivo.setBackground(COLOR_BTN_ACTIVO);
		botonActivo.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(2, 6, 2, 2, Color.YELLOW),
				BorderFactory.createEmptyBorder(0, 8, 0, 10)));
	}
}