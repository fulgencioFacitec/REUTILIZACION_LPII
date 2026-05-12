package py.edu.facitec.proyecto_ventas.app;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JToolBar;
import py.edu.facitec.reutilizacion.paneles.PanelFondo;
import py.edu.facitec.proyecto_ventas.vista.VentanaCliente;
import py.edu.facitec.reutilizacion.botones.MiBoton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.SwingConstants;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private VentanaCliente vCliente;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaPrincipal frame = new VentanaPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaPrincipal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		//maximizar
		setExtendedState(MAXIMIZED_BOTH);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("Archivo");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Cliente");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirRegistroCliente();
			}
		});
		mnNewMenu.add(mntmNewMenuItem);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Vendedor");
		mnNewMenu.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Categoria");
		mnNewMenu.add(mntmNewMenuItem_2);
		
		JMenuItem mntmNewMenuItem_3 = new JMenuItem("Producto");
		mnNewMenu.add(mntmNewMenuItem_3);
		
		JMenu mnNewMenu_1 = new JMenu("Transacciones");
		menuBar.add(mnNewMenu_1);
		
		JMenuItem mntmNewMenuItem_4 = new JMenuItem("Ventas");
		mnNewMenu_1.add(mntmNewMenuItem_4);
		
		JMenu mnNewMenu_2 = new JMenu("Reportes");
		menuBar.add(mnNewMenu_2);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JToolBar toolBar = new JToolBar();
		contentPane.add(toolBar, BorderLayout.NORTH);
		
		MiBoton mbtnTexto = new MiBoton();
		mbtnTexto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirRegistroCliente();
			}
		});
		mbtnTexto.setText("Cliente");
		toolBar.add(mbtnTexto);
		
		MiBoton mbtnTexto_1 = new MiBoton();
		mbtnTexto_1.setText("Producto");
		toolBar.add(mbtnTexto_1);
		
		MiBoton mbtnTexto_2 = new MiBoton();
		mbtnTexto_2.setText("Vendedor");
		toolBar.add(mbtnTexto_2);
		
		PanelFondo panelFondo = new PanelFondo();
		panelFondo.setFondo("fondo.png");
		contentPane.add(panelFondo, BorderLayout.CENTER);

	}
	
	//abrir el panel abm
	private void abrirRegistroCliente() {
		vCliente = new VentanaCliente();
		vCliente.setUpController();
		vCliente.setVisible(true);
	}
	
	private void abrirRegistroProducto() {
		//TODO
	}

}
