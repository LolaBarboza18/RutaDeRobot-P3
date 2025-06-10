package interfaz;


import javax.swing.*;
import java.awt.*;

public class PanelEstado extends JPanel {

	private static final long serialVersionUID = 1L;

	private JLabel estatus;

	/**
	 * Create the application.
	 */
	public PanelEstado() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		setLayout(new BorderLayout());
		setBorder(BorderFactory.createLoweredBevelBorder());
		setPreferredSize(new Dimension(0, 30));

		estatus = new JLabel("Listo");
		estatus.setFont(new Font("Arial", Font.PLAIN, 12));

		JPanel estado = new JPanel(new BorderLayout());
		estado.add(estatus, BorderLayout.WEST);

		add(estado, BorderLayout.CENTER);
	}

	public void setEstatus(String s) {
		estatus.setText(s);
		estatus.repaint();
	}

}

