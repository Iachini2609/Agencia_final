package GUI;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class PanelFondoPatron extends JPanel {

	private static final long serialVersionUID = 1L;
	private Image imagenPatron;
	private final int tamanoIcono = 75;  // Tamaño de cada palmerita
	private final int espaciado = 130;   // Distancia entre una y otra
	private final float opacidad = 0.14f; // Transparencia (0.10f a 0.20f queda sutil)

	public PanelFondoPatron() {
		ImageIcon icono = new ImageIcon(PanelFondoPatron.class.getResource("/imgenes/logo2.png"));
		imagenPatron = icono.getImage().getScaledInstance(tamanoIcono, tamanoIcono, Image.SCALE_SMOOTH);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g.create();
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		// 1. Fondo con degradado rojo moderno (menos plano que Color.RED)
		GradientPaint degradado = new GradientPaint(
				0, 0, new Color(220, 15, 20),
				getWidth(), getHeight(), new Color(145, 0, 10));
		g2d.setPaint(degradado);
		g2d.fillRect(0, 0, getWidth(), getHeight());

		// 2. Patrón repetido del logo en diagonal (efecto marca de agua)
		if (imagenPatron != null) {
			g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacidad));

			int fila = 0;
			for (int y = -20; y < getHeight() + espaciado; y += espaciado) {
				int desplazamientoX = (fila % 2 == 0) ? 0 : espaciado / 2; // Intercalado tipo mosaico
				for (int x = -espaciado; x < getWidth() + espaciado; x += espaciado) {
					g2d.drawImage(imagenPatron, x + desplazamientoX, y, this);
				}
				fila++;
			}
		}

		g2d.dispose();
	}
}