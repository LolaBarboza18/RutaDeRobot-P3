package tp3_p3;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class PanelControl extends JPanel {

	private JButton ejecutarFuerzaBruta;
    private JButton ejecutarConPoda;
    private JButton limpiarResultados;
    private JButton cargarGrilla;
    
    private JCheckBox mostrarCamino;
    private JCheckBox resultadosDetalles;
    private JCheckBox opcionesComparacion;
    
    private JLabel infoGrilla;
    private JLabel caminoValido;
    
    private PanelEstado panelEstado;

	/**
	 * Create the application.
	 */
	public PanelControl() {
		initialize();
		panelLayout();
        setupEventHandlers();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		setBorder(BorderFactory.createTitledBorder(
	            BorderFactory.createEtchedBorder(), 
	            "Panel de Control", 
	            TitledBorder.CENTER, 
	            TitledBorder.TOP));

		ejecutarFuerzaBruta = new JButton("Ejecutar Fuerza Bruta");
		ejecutarFuerzaBruta.setPreferredSize(new Dimension(180, 30));
		ejecutarFuerzaBruta.setToolTipText("Ejecuta el algoritmo de fuerza bruta sin poda");
	        
		ejecutarConPoda = new JButton("Ejecutar con Poda");
		ejecutarConPoda.setPreferredSize(new Dimension(180, 30));
		ejecutarConPoda.setToolTipText("Ejecuta el algoritmo con estrategias de poda");

		limpiarResultados = new JButton("Limpiar Resultados");
		limpiarResultados.setPreferredSize(new Dimension(180, 30));

		cargarGrilla = new JButton("Cargar Archivo");
		cargarGrilla.setPreferredSize(new Dimension(120, 25));
	        
		mostrarCamino = new JCheckBox("Mostrar camino encontrado", true);
		resultadosDetalles = new JCheckBox("Resultados detallados", false);
		opcionesComparacion = new JCheckBox("Comparar métodos", true);

		infoGrilla = new JLabel("Grilla: 4x4 (16 celdas)" // se actualiza con metodo
				);
		infoGrilla.setFont(new Font("Arial", Font.BOLD, 12));
	        
		caminoValido = new JLabel("Estado: Sin ejecutar");
		caminoValido.setFont(new Font("Arial", Font.ITALIC, 11));
	        
	}
	
	 public void setPanelEstado(PanelEstado panelEstado) {
	        this.panelEstado = panelEstado;
	    }
	 
	private void panelLayout() {
        setLayout(new BorderLayout());
        
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        // GridBagConstraints: sirve para manejar características de los componentes
        // que estén siendo mostrados en pantalla con GridBagLayout, un tipo de Layout
        // como BoxLayout, BorderLayout, etc
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panelPrincipal.add(crearPanelInfo(), gbc);
        
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        panelPrincipal.add(cargarGrilla, gbc);


        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panelPrincipal.add(new JSeparator(), gbc);
        
        gbc.gridwidth = 2;
        gbc.gridx = 0; gbc.gridy = 3;
        panelPrincipal.add(ejecutarFuerzaBruta, gbc);
        
        gbc.gridy = 4;
        panelPrincipal.add(ejecutarConPoda, gbc);
        
        gbc.gridy = 5;
        panelPrincipal.add(crearPanelOpciones(), gbc);
        
        gbc.gridy = 6;
        panelPrincipal.add(limpiarResultados, gbc);
        
        // todos los gbc.metodos son reservados de la clase GridBagContraints
        // esto es de AWT para interfaz grafica java, ahora asumo que también
        // hay algo similar en WB/Swing, después lo combiaré o lo dejo así y ya fue xd
        
        add(panelPrincipal, BorderLayout.CENTER);
    }
    
    private JPanel crearPanelInfo() {
        JPanel infoPanel = new JPanel(new GridLayout(2, 1, 0, 2));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Información"));
        infoPanel.add(infoGrilla);
        infoPanel.add(caminoValido);
        return infoPanel;
    }
    
    private JPanel crearPanelOpciones() {
        JPanel panelOpciones = new JPanel(new GridLayout(3, 1, 0, 2));
        panelOpciones.setBorder(BorderFactory.createTitledBorder("Opciones"));
        panelOpciones.add(mostrarCamino);
        panelOpciones.add(resultadosDetalles);
        panelOpciones.add(opcionesComparacion);
        return panelOpciones;
    }
    
    private void setupEventHandlers() {
        // los event handlers se conectan con la lógica de negocio
        // por ahora dejo todo vacio :9
        
    	ejecutarFuerzaBruta.addActionListener(e -> {
            setBotones(false);
            panelEstado.setEstatus("Ejecutando fuerza bruta...");
            //lógica de fuerza bruta
        });
        
        ejecutarConPoda.addActionListener(e -> {
            setBotones(false);
            panelEstado.setEstatus("Ejecutando con poda...");
            //lógica con podas
        });
        
        limpiarResultados.addActionListener(e -> {
            //limpiar resultados
            caminoValido.setText("Estado: Sin ejecutar");
            if (panelEstado != null) {
                panelEstado.setEstatus("Resultados limpiados");
            }
        });
    }
    
    public void setBotones(boolean enabled) {
        ejecutarFuerzaBruta.setEnabled(enabled);
        ejecutarConPoda.setEnabled(enabled);
        cargarGrilla.setEnabled(enabled);
 
    }
    
    public void actualizarInfoGrilla(int f, int c) {
        infoGrilla.setText(String.format("Grilla: %dx%d (%d celdas)", f, c, f * c));
        
        int totalPasos = f + c - 1;
        if (totalPasos % 2 == 0) {
            caminoValido.setText("Estado: Posible encontrar camino válido");
            caminoValido.setForeground(new Color(0, 120, 0));
        } else {
        	caminoValido.setText("Estado: Imposible (número impar de pasos)");
        	caminoValido.setForeground(Color.RED);
        }
    }
    
    public void setEstadoEjecucion(String estado) {
    	caminoValido.setText("Estado: " + estado);
    	caminoValido.setForeground(Color.BLUE);
    }
    
    public void setCaminoValidoEncontrado(boolean encontrado) {
        if (encontrado) {
        	caminoValido.setText("Estado: Camino válido encontrado");
        	caminoValido.setForeground(new Color(0, 120, 0));
        } else {
        	caminoValido.setText("Estado: No se encontró camino válido");
        	caminoValido.setForeground(Color.RED);
        }
    }
    
    //getters 
    public boolean estaActivadoMostrarCamino() {
        return mostrarCamino.isSelected();
    }
    
    public boolean estaActivadoResultadosDetallados() {
        return resultadosDetalles.isSelected();
    }
    
    public boolean estaActivadoCompararMetodos() {
    	 return opcionesComparacion.isSelected();
    }
    
}
