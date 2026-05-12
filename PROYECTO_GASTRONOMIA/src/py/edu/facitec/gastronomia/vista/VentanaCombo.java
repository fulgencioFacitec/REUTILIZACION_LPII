package py.edu.facitec.gastronomia.vista;

import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import py.edu.facitec.gastronomia.controladores.VentanaComboController;
import py.edu.facitec.reutilizacion.ventanas.VentanaGenerica;
import java.awt.Font;
import javax.swing.SwingConstants;

public class VentanaCombo extends VentanaGenerica {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldNombre;
	private JTextField textFieldDescripcion;
	private JTextField textFieldPrecio;

	public static void main(String[] args) {
		try {
			VentanaCombo dialog = new VentanaCombo();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setUpController();
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public VentanaComboController setUpController() {
		return new VentanaComboController(this);
	}

	public VentanaCombo() {
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNombre.setBounds(10, 27, 116, 30);
		getPanelFormulario().add(lblNombre);
		
		textFieldNombre = new JTextField();
		textFieldNombre.setBounds(132, 30, 204, 20);
		getPanelFormulario().add(textFieldNombre);
		textFieldNombre.setColumns(10);
		
		JLabel lblDescripcion = new JLabel("Descripcion");
		lblDescripcion.setHorizontalAlignment(SwingConstants.RIGHT);
		lblDescripcion.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblDescripcion.setBounds(10, 56, 116, 30);
		getPanelFormulario().add(lblDescripcion);
		
		textFieldDescripcion = new JTextField();
		textFieldDescripcion.setBounds(132, 62, 204, 20);
		getPanelFormulario().add(textFieldDescripcion);
		textFieldDescripcion.setColumns(10);
		
		JLabel lblPrecio = new JLabel("Precio");
		lblPrecio.setHorizontalAlignment(SwingConstants.RIGHT);
		lblPrecio.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblPrecio.setBounds(10, 85, 116, 30);
		getPanelFormulario().add(lblPrecio);
		
		textFieldPrecio = new JTextField();
		textFieldPrecio.setBounds(132, 91, 86, 20);
		getPanelFormulario().add(textFieldPrecio);
		textFieldPrecio.setColumns(10);
		
		JLabel lblEstado = new JLabel("Estado");
		lblEstado.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEstado.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblEstado.setBounds(10, 118, 116, 28);
		getPanelFormulario().add(lblEstado);
		
		JCheckBox chckbxActivo = new JCheckBox("Activo");
		chckbxActivo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		chckbxActivo.setBounds(131, 119, 116, 23);
		getPanelFormulario().add(chckbxActivo);
	}

	@Override
	protected String getTitulo() {
		return "Registro de Combos";
	}

	@Override
	protected String getTituloFormulario() {
		return "Datos del Combo";
	}
}
