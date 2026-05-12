package py.edu.facitec.gastronomia.vista;

import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import py.edu.facitec.gastronomia.controladores.VentanaMesaController;
import py.edu.facitec.reutilizacion.ventanas.VentanaGenerica;
import java.awt.Font;
import javax.swing.SwingConstants;

public class VentanaMesa extends VentanaGenerica {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldNumero;
	private JTextField textFieldCapacidad;

	public static void main(String[] args) {
		try {
			VentanaMesa dialog = new VentanaMesa();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setUpController();
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public VentanaMesaController setUpController() {
		return new VentanaMesaController(this);
	}

	public VentanaMesa() {
		JLabel lblNumero = new JLabel("Numero");
		lblNumero.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNumero.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNumero.setBounds(10, 27, 116, 30);
		getPanelFormulario().add(lblNumero);
		
		textFieldNumero = new JTextField();
		textFieldNumero.setBounds(132, 30, 86, 20);
		getPanelFormulario().add(textFieldNumero);
		textFieldNumero.setColumns(10);
		
		JLabel lblCapacidad = new JLabel("Capacidad");
		lblCapacidad.setHorizontalAlignment(SwingConstants.RIGHT);
		lblCapacidad.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblCapacidad.setBounds(10, 66, 116, 30);
		getPanelFormulario().add(lblCapacidad);
		
		textFieldCapacidad = new JTextField();
		textFieldCapacidad.setBounds(132, 69, 86, 20);
		getPanelFormulario().add(textFieldCapacidad);
		textFieldCapacidad.setColumns(10);
		
		JLabel lblEstado = new JLabel("Estado");
		lblEstado.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEstado.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblEstado.setBounds(10, 105, 116, 28);
		getPanelFormulario().add(lblEstado);
		
		JCheckBox chckbxActivo = new JCheckBox("Activo");
		chckbxActivo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		chckbxActivo.setBounds(131, 106, 116, 23);
		getPanelFormulario().add(chckbxActivo);
	}

	@Override
	protected String getTitulo() {
		return "Registro de Mesas";
	}

	@Override
	protected String getTituloFormulario() {
		return "Datos de la Mesa";
	}
}
