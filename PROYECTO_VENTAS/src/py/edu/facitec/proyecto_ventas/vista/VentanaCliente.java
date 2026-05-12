package py.edu.facitec.proyecto_ventas.vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import py.edu.facitec.proyecto_ventas.controladores.VentanaClienteController;
import py.edu.facitec.reutilizacion.ventanas.VentanaGenerica;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JFormattedTextField;
import com.toedter.calendar.JDateChooser;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaCliente extends VentanaGenerica {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaCliente dialog = new VentanaCliente();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			//Instanciamos el controlador antes de mostrar
			dialog.setUpController();
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	//Metodo que instancia el controlador
	public VentanaClienteController setUpController () {
		return new VentanaClienteController(this);
	}

	/**
	 * Create the dialog.
	 */
	public VentanaCliente() {
		
		JLabel lblNewLabel = new JLabel("Documento");
		lblNewLabel.setBounds(10, 81, 124, 14);
		getPanelFormulario().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Telefono");
		lblNewLabel_1.setBounds(10, 106, 124, 14);
		getPanelFormulario().add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Email");
		lblNewLabel_2.setBounds(10, 139, 124, 14);
		getPanelFormulario().add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Fecha de Renacimiento");
		lblNewLabel_3.setBounds(10, 173, 124, 14);
		getPanelFormulario().add(lblNewLabel_3);
		
		textField = new JTextField();
		textField.setBounds(132, 22, 204, 20);
		getPanelFormulario().add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(142, 24, 204, 20);
		getPanelFormulario().add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setBounds(132, 78, 86, 20);
		getPanelFormulario().add(textField_2);
		textField_2.setColumns(10);
		
		textField_3 = new JTextField();
		textField_3.setBounds(132, 103, 86, 20);
		getPanelFormulario().add(textField_3);
		textField_3.setColumns(10);
		
		textField_4 = new JTextField();
		textField_4.setBounds(132, 136, 204, 20);
		getPanelFormulario().add(textField_4);
		textField_4.setColumns(10);
		
		lblNewLabel_4 = new JLabel("Nombre");
		lblNewLabel_4.setBounds(10, 27, 124, 14);
		getPanelFormulario().add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("Apellido");
		lblNewLabel_5.setBounds(10, 56, 124, 14);
		getPanelFormulario().add(lblNewLabel_5);
		
		JDateChooser dateChooser = new JDateChooser();
		dateChooser.getCalendarButton().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		dateChooser.setBounds(148, 167, 106, 20);
		getPanelFormulario().add(dateChooser);
		
		JLabel lblNewLabel_3_1 = new JLabel("Estado");
		lblNewLabel_3_1.setBounds(79, 223, 46, 14);
		getPanelFormulario().add(lblNewLabel_3_1);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Activo");
		chckbxNewCheckBox.setBounds(131, 219, 87, 23);
		getPanelFormulario().add(chckbxNewCheckBox);
		
	}

	@Override
	protected String getTitulo() {
		return "Registro de clientes";
	}

	@Override
	protected String getTituloFormulario() {
		return "Datos del cliente";
	}
}
