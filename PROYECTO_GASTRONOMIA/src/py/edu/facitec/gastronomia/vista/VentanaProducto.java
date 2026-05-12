package py.edu.facitec.gastronomia.vista;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import py.edu.facitec.gastronomia.controladores.VentanaProductoController;
import py.edu.facitec.reutilizacion.ventanas.VentanaGenerica;
import java.awt.Font;
import javax.swing.SwingConstants;

public class VentanaProducto extends VentanaGenerica {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldNombre;
	private JTextField textFieldDescripcion;
	private JTextField textFieldPrecio;
	private JComboBox<Object> comboBoxCategoria;

	public static void main(String[] args) {
		try {
			VentanaProducto dialog = new VentanaProducto();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setUpController();
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public VentanaProductoController setUpController() {
		return new VentanaProductoController(this);
	}

	public VentanaProducto() {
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
		
		JLabel lblPrecio = new JLabel("Precio Venta");
		lblPrecio.setHorizontalAlignment(SwingConstants.RIGHT);
		lblPrecio.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblPrecio.setBounds(10, 85, 116, 30);
		getPanelFormulario().add(lblPrecio);
		
		textFieldPrecio = new JTextField();
		textFieldPrecio.setBounds(132, 91, 86, 20);
		getPanelFormulario().add(textFieldPrecio);
		textFieldPrecio.setColumns(10);
		
		JLabel lblCategoria = new JLabel("Categoria");
		lblCategoria.setHorizontalAlignment(SwingConstants.RIGHT);
		lblCategoria.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblCategoria.setBounds(10, 118, 116, 30);
		getPanelFormulario().add(lblCategoria);
		
		comboBoxCategoria = new JComboBox<Object>();
		comboBoxCategoria.setBounds(132, 124, 204, 20);
		getPanelFormulario().add(comboBoxCategoria);
		
		JLabel lblEstado = new JLabel("Estado");
		lblEstado.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEstado.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblEstado.setBounds(10, 153, 116, 28);
		getPanelFormulario().add(lblEstado);
		
		JCheckBox chckbxActivo = new JCheckBox("Activo");
		chckbxActivo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		chckbxActivo.setBounds(131, 154, 116, 23);
		getPanelFormulario().add(chckbxActivo);
	}

	@Override
	protected String getTitulo() {
		return "Registro de Productos";
	}

	@Override
	protected String getTituloFormulario() {
		return "Datos del Producto";
	}

	public JTextField getTextFieldNombre() {
		return textFieldNombre;
	}

	public JTextField getTextFieldDescripcion() {
		return textFieldDescripcion;
	}

	public JTextField getTextFieldPrecio() {
		return textFieldPrecio;
	}

	public JComboBox<Object> getComboBoxCategoria() {
		return comboBoxCategoria;
	}
}
