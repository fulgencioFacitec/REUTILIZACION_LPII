package py.edu.facitec.gastronomia.vista;

import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import py.edu.facitec.gastronomia.controladores.VentanaFuncionarioController;
import py.edu.facitec.reutilizacion.ventanas.VentanaGenerica;
import java.awt.Font;
import javax.swing.SwingConstants;

public class VentanaFuncionario extends VentanaGenerica {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldNombre;
	private JTextField textFieldApellido;
	private JTextField textFieldCi;
	private JTextField textFieldTelefono;
	private JTextField textFieldEmail;
	private JTextField textFieldCargo;

	public static void main(String[] args) {
		try {
			VentanaFuncionario dialog = new VentanaFuncionario();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setUpController();
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public VentanaFuncionarioController setUpController() {
		return new VentanaFuncionarioController(this);
	}

	public VentanaFuncionario() {
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNombre.setBounds(10, 27, 116, 30);
		getPanelFormulario().add(lblNombre);
		
		textFieldNombre = new JTextField();
		textFieldNombre.setBounds(132, 30, 204, 20);
		getPanelFormulario().add(textFieldNombre);
		textFieldNombre.setColumns(10);
		
		JLabel lblApellido = new JLabel("Apellido");
		lblApellido.setHorizontalAlignment(SwingConstants.RIGHT);
		lblApellido.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblApellido.setBounds(10, 56, 116, 26);
		getPanelFormulario().add(lblApellido);
		
		textFieldApellido = new JTextField();
		textFieldApellido.setBounds(132, 62, 204, 20);
		getPanelFormulario().add(textFieldApellido);
		textFieldApellido.setColumns(10);
		
		JLabel lblCi = new JLabel("Documento");
		lblCi.setHorizontalAlignment(SwingConstants.RIGHT);
		lblCi.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblCi.setBounds(10, 81, 116, 34);
		getPanelFormulario().add(lblCi);
		
		textFieldCi = new JTextField();
		textFieldCi.setBounds(132, 86, 86, 20);
		getPanelFormulario().add(textFieldCi);
		textFieldCi.setColumns(10);
		
		JLabel lblTelefono = new JLabel("Telefono");
		lblTelefono.setHorizontalAlignment(SwingConstants.RIGHT);
		lblTelefono.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblTelefono.setBounds(10, 113, 116, 30);
		getPanelFormulario().add(lblTelefono);
		
		textFieldTelefono = new JTextField();
		textFieldTelefono.setBounds(132, 116, 86, 20);
		getPanelFormulario().add(textFieldTelefono);
		textFieldTelefono.setColumns(10);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEmail.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblEmail.setBounds(10, 139, 116, 30);
		getPanelFormulario().add(lblEmail);
		
		textFieldEmail = new JTextField();
		textFieldEmail.setBounds(132, 142, 204, 20);
		getPanelFormulario().add(textFieldEmail);
		textFieldEmail.setColumns(10);
		
		JLabel lblCargo = new JLabel("Cargo");
		lblCargo.setHorizontalAlignment(SwingConstants.RIGHT);
		lblCargo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblCargo.setBounds(10, 173, 116, 30);
		getPanelFormulario().add(lblCargo);
		
		textFieldCargo = new JTextField();
		textFieldCargo.setBounds(132, 179, 204, 20);
		getPanelFormulario().add(textFieldCargo);
		textFieldCargo.setColumns(10);
		
		JLabel lblEstado = new JLabel("Estado");
		lblEstado.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEstado.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblEstado.setBounds(10, 206, 116, 28);
		getPanelFormulario().add(lblEstado);
		
		JCheckBox chckbxActivo = new JCheckBox("Activo");
		chckbxActivo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		chckbxActivo.setBounds(131, 207, 116, 23);
		getPanelFormulario().add(chckbxActivo);
	}

	@Override
	protected String getTitulo() {
		return "Registro de Funcionarios";
	}

	@Override
	protected String getTituloFormulario() {
		return "Datos del Funcionario";
	}
}
