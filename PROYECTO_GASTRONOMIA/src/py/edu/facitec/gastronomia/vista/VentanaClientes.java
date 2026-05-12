package py.edu.facitec.gastronomia.vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;

import py.edu.facitec.gastronomia.controladores.VentanaClienteController;
import py.edu.facitec.reutilizacion.ventanas.VentanaGenerica;
import java.awt.Font;
import javax.swing.SwingConstants;

public class VentanaClientes extends VentanaGenerica {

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
			VentanaClientes dialog = new VentanaClientes();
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
	public VentanaClientes() {
		getContentPane().setFont(new Font("Tahoma", Font.PLAIN, 20));
		
		JLabel lblNewLabel = new JLabel("Documento");
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(10, 81, 116, 34);
		getPanelFormulario().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Telefono");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(10, 113, 116, 30);
		getPanelFormulario().add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Email");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(10, 139, 116, 30);
		getPanelFormulario().add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Fecha de Nacimiento");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(10, 173, 186, 26);
		getPanelFormulario().add(lblNewLabel_3);
		
		textField = new JTextField();
		textField.setBounds(132, 30, 204, 20);
		getPanelFormulario().add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(132, 62, 204, 20);
		getPanelFormulario().add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setBounds(132, 86, 86, 20);
		getPanelFormulario().add(textField_2);
		textField_2.setColumns(10);
		
		textField_3 = new JTextField();
		textField_3.setBounds(132, 116, 86, 20);
		getPanelFormulario().add(textField_3);
		textField_3.setColumns(10);
		
		textField_4 = new JTextField();
		textField_4.setBounds(132, 142, 204, 20);
		getPanelFormulario().add(textField_4);
		textField_4.setColumns(10);
		
		lblNewLabel_4 = new JLabel("Nombre");
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_4.setBounds(10, 27, 116, 30);
		getPanelFormulario().add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("Apellido");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_5.setBounds(10, 56, 116, 26);
		getPanelFormulario().add(lblNewLabel_5);
		
		JDateChooser dateChooser = new JDateChooser();
		dateChooser.getCalendarButton().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		dateChooser.setBounds(200, 179, 136, 20);
		getPanelFormulario().add(dateChooser);
		
		JLabel lblNewLabel_3_1 = new JLabel("Estado");
		lblNewLabel_3_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_3_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_3_1.setBounds(10, 206, 116, 28);
		getPanelFormulario().add(lblNewLabel_3_1);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Activo");
		chckbxNewCheckBox.setFont(new Font("Tahoma", Font.PLAIN, 20));
		chckbxNewCheckBox.setBounds(131, 207, 116, 23);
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
