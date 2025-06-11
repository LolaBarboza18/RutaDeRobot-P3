package interfaz;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;


public class Menu extends JFrame {

	private JFrame frame;
	private Image menuImagen;
	private Image icono;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Menu window = new Menu();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Menu() {
		menuImagen = new ImageIcon(getClass().getResource("/Optimización de Ruta de Robot.png")).getImage();
		icono = new ImageIcon(getClass().getResource("/robotSimpatico.png")).getImage();

		initialize();
	}

	private void initialize() {
		frame = new JFrame();
		frame.setSize(1200,800);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setTitle("Optimización de Ruta de Robot");
		frame.setIconImage(icono);
			
		
		JPanel fondo = agregarFondo(menuImagen);

		JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10)); 
		panel.setOpaque(false);

		JButton iniciar = new JButton("Comenzar");
		iniciar.addActionListener(e -> iniciarPrograma());
		panel.add(iniciar);

		JButton reglasButton = new JButton("Cómo funciona");
		reglasButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, 
		        "¿Cómo funciona?\n"
		        + "- El robot empieza en la esquina superior izquierda y debe llegar a la esquina inferior derecha.\n"
		        + "- Solo puede moverse hacia la derecha o hacia abajo.\n"
		        + "- Cada celda tiene una carga: +1 (positiva) o -1 (negativa).\n"
		        + "- El objetivo es encontrar un camino con igual cantidad de cargas positivas y negativas.\n"
		        + "- La aplicación explora todos los caminos posibles y muestra si existe al menos uno válido.\n"
		        ));
		panel.add(reglasButton);

		JButton devsButton = new JButton("Devs");
		devsButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, 
				"Este juego fue creado por: \n"
						+ "Nicole, Lola, Fede y Lucia."));
		panel.add(devsButton);
		

		fondo.add(panel);
		frame.getContentPane().add(fondo); 
		frame.setVisible(true); 
	}

	private void iniciarPrograma() {		
		Vista vista = new Vista();
		Component contenidoVista = vista.getFrame();

		actualizarPantalla(contenidoVista);
	}

	private void actualizarPantalla(Component contenidoVista) {
		frame.getContentPane().removeAll();
		frame.getContentPane().add(contenidoVista, BorderLayout.CENTER);
		frame.revalidate();
		frame.repaint();
	}

	private JPanel agregarFondo (Image im){
		JPanel fondo = new JPanel() {
			private Image imagen = im;

			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				if (imagen != null) {
					g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
				}
			}
		};
		fondo.setLayout(new GridBagLayout());
		return fondo;
	}


}
