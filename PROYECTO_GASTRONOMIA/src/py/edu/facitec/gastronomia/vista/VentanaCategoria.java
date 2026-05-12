package py.edu.facitec.gastronomia.vista;

import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import py.edu.facitec.gastronomia.controladores.VentanaCategoriaController;
import py.edu.facitec.reutilizacion.ventanas.VentanaGenerica;
import java.awt.Font;
import javax.swing.SwingConstants;

public class VentanaCategoria extends VentanaGenerica {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldDescripcion;

	public static void main(String[] args) {
		try {
			VentanaCategoria dialog = new VentanaCategoria();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setUpController();
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public VentanaCategoriaController setUpController() {
		return new VentanaCategoriaController(this);
	}

	public VentanaCategoria() {
		JLabel lblDescripcion = new JLabel("Descripcion");
		lblDescripcion.setHorizontalAlignment(SwingConstants.RIGHT);
		lblDescripcion.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblDescripcion.setBounds(10, 27, 132, 30);
		getPanelFormulario().add(lblDescripcion);
		
		textFieldDescripcion = new JTextField();
		textFieldDescripcion.setBounds(148, 33, 204, 20);
		getPanelFormulario().add(textFieldDescripcion);
		textFieldDescripcion.setColumns(10);
		
		JLabel lblEstado = new JLabel("Estado");
		lblEstado.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEstado.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblEstado.setBounds(10, 66, 132, 28);
		getPanelFormulario().add(lblEstado);
		
		JCheckBox chckbxActivo = new JCheckBox("Activo");
		chckbxActivo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		chckbxActivo.setBounds(148, 67, 116, 23);
		getPanelFormulario().add(chckbxActivo);
	}

	@Override
	protected String getTitulo() {
		return "Registro de Categorias";
	}

	@Override
	protected String getTituloFormulario() {
		return "Datos de la Categoria";
	}
}
