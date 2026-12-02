package GUI;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import Controlador.AdministradorControlador;
import Controlador.EmpleadoControlador;
import Modelo.Administrador;
import Modelo.Empleado;

public class Inicio extends JFrame {

	private static final long serialVersionUID = 1L;
	private static final int PUERTO_INSTANCIA_UNICA = 48721;
	private static ServerSocket socketInstanciaUnica;

	private JPanel contentPane;
	private JTextField txt_dni;
	private JPasswordField txtContrasenia;

	public static void main(String[] args) {
		if (!asegurarInstanciaUnica()) {
			// Ya había una instancia abierta: se le avisó que pase al frente y salimos
			System.exit(0);
			return;
		}

		EventQueue.invokeLater(() -> {
			try {
				Inicio frame = new Inicio();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	private static boolean asegurarInstanciaUnica() {
		try {
			socketInstanciaUnica = new ServerSocket(PUERTO_INSTANCIA_UNICA, 10, InetAddress.getLoopbackAddress());
			Thread hiloEscucha = new Thread(() -> {
				while (!socketInstanciaUnica.isClosed()) {
					try (Socket cliente = socketInstanciaUnica.accept();
						 BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()))) {
						String msg = in.readLine();
						if ("TRAER_AL_FRENTE".equals(msg)) {
							SwingUtilities.invokeLater(Inicio::traerVentanaActivaAlFrente);
						}
					} catch (Exception ignored) {
					}
				}
			}, "Hilo-Instancia-Unica");
			hiloEscucha.setDaemon(true);
			hiloEscucha.start();
			return true;
		} catch (Exception e) {
			// El puerto ya está ocupado: avisar a la instancia abierta que pase al frente
			try (Socket s = new Socket(InetAddress.getLoopbackAddress(), PUERTO_INSTANCIA_UNICA);
				 PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
				out.println("TRAER_AL_FRENTE");
			} catch (Exception ignored) {
			}
			return false;
		}
	}

	private static void traerVentanaActivaAlFrente() {
		for (Window w : Window.getWindows()) {
			if (w instanceof JFrame && w.isVisible()) {
				JFrame f = (JFrame) w;
				if ((f.getExtendedState() & Frame.ICONIFIED) != 0) {
					f.setExtendedState(f.getExtendedState() & ~Frame.ICONIFIED);
				}
				f.setVisible(true);
				f.toFront();
				f.requestFocus();
				// Truco en Windows para forzar que pase por encima de otras ventanas
				f.setAlwaysOnTop(true);
				f.setAlwaysOnTop(false);
				break;
			}
		}
	}

	public Inicio() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Inicio.class.getResource("/imgenes/logo2.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 424, 521);
		setResizable(false);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		PanelFondoPatron panel = new PanelFondoPatron();
		panel.setForeground(Color.WHITE);
		panel.setBounds(0, 0, 420, 494);
		contentPane.add(panel);
		panel.setLayout(null);

		ImageIcon originalIcon = new ImageIcon(Inicio.class.getResource("/imgenes/logo hd.png"));
		Image originalImage = originalIcon.getImage();

		Image scaledImage = originalImage.getScaledInstance(250, 250, Image.SCALE_SMOOTH);
		ImageIcon iconoEscalado = new ImageIcon(scaledImage);

		JLabel label = new JLabel(iconoEscalado);
		label.setBounds(82, 10, 250, 250);
		panel.add(label);

		JLabel lbl_dni = new JLabel("DNI");
		lbl_dni.setForeground(Color.WHITE);
		lbl_dni.setBackground(Color.WHITE);
		lbl_dni.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_dni.setBounds(187, 236, 45, 38);
		panel.add(lbl_dni);

		txt_dni = new JTextField();
		txt_dni.setFont(new Font("Tahoma", Font.PLAIN, 17));
		txt_dni.setBounds(124, 268, 171, 27);
		panel.add(txt_dni);
		txt_dni.setColumns(10);

		JLabel lbl_contrasenia = new JLabel("CONTRASEÑA");
		lbl_contrasenia.setForeground(Color.WHITE);
		lbl_contrasenia.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_contrasenia.setBounds(142, 318, 136, 38);
		panel.add(lbl_contrasenia);

		JButton btn_IniciarSesion = new JButton("Iniciar Sesion");
		btn_IniciarSesion.setIcon(new ImageIcon(Inicio.class.getResource("/imgenes/icono de inicio de sesion.png")));
		btn_IniciarSesion.setBackground(new Color(240, 240, 240));
		btn_IniciarSesion.setForeground(Color.BLACK);
		btn_IniciarSesion.setFocusPainted(false);
		btn_IniciarSesion.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		btn_IniciarSesion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

		btn_IniciarSesion.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				btn_IniciarSesion.setBackground(new Color(60, 63, 65));
				btn_IniciarSesion.setForeground(Color.WHITE);
			}

			public void mouseExited(MouseEvent e) {
				btn_IniciarSesion.setBackground(new Color(240, 240, 240));
				btn_IniciarSesion.setForeground(Color.BLACK);
			}
		});
		btn_IniciarSesion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String usuario = txt_dni.getText().trim();
				@SuppressWarnings("deprecation")
				String contrasenia = txtContrasenia.getText().trim();

				EmpleadoControlador empleadoControlador = new EmpleadoControlador("Agencia.db");
				AdministradorControlador adminControlador = new AdministradorControlador();

				try {
					Administrador admin = adminControlador.buscarPorUsuarioYContrasenia(usuario, contrasenia);
					if (admin != null) {
						PantallaAdmin pantallaAdmin = new PantallaAdmin();
						pantallaAdmin.setVisible(true);
						dispose();
						return;
					}

					Empleado empleado = empleadoControlador.buscarPorDniYContrasenia(usuario, contrasenia);
					if (empleado != null) {
						PantallaEmpleado pantallaEmpleado = new PantallaEmpleado(empleado);
						pantallaEmpleado.setVisible(true);
						dispose();
						return;
					}

					JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
				} finally {
					empleadoControlador.cerrarConexion();
					adminControlador.cerrarConexion();
				}
			}
		});
		btn_IniciarSesion.setFont(new Font("Tahoma", Font.BOLD, 18));
		btn_IniciarSesion.setBounds(98, 414, 223, 39);
		panel.add(btn_IniciarSesion);
		getRootPane().setDefaultButton(btn_IniciarSesion);

		txtContrasenia = new JPasswordField();
		txtContrasenia.setFont(new Font("Tahoma", Font.PLAIN, 21));
		txtContrasenia.setBounds(124, 358, 171, 27);
		panel.add(txtContrasenia);

		registrarAtajoConfiguracionBD();
	}

	private void registrarAtajoConfiguracionBD() {
		AbstractAction accionAbrirConfig = new AbstractAction() {
			private static final long serialVersionUID = 1L;

			@Override
			public void actionPerformed(ActionEvent e) {
				DialogoConfiguracionBD dlg = new DialogoConfiguracionBD(Inicio.this);
				dlg.setVisible(true);
			}
		};

		getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
				.put(KeyStroke.getKeyStroke(KeyEvent.VK_B, InputEvent.CTRL_DOWN_MASK), "abrirConfigBD");
		getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
				.put(KeyStroke.getKeyStroke(KeyEvent.VK_F, InputEvent.CTRL_DOWN_MASK), "abrirConfigBD");
		getRootPane().getActionMap().put("abrirConfigBD", accionAbrirConfig);
	}
}