package py.edu.facitec.gastronomia.vista;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;

import py.edu.facitec.gastronomia.controladores.VentanaPedidoController;
import py.edu.facitec.reutilizacion.ventanas.VentanaGenerica;
import java.awt.Font;
import javax.swing.SwingConstants;

public class VentanaPedido extends VentanaGenerica {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldTotal;
	private JComboBox<Object> comboBoxTipo;
	private JComboBox<Object> comboBoxCliente;
	private JComboBox<Object> comboBoxFuncionario;
	private JComboBox<Object> comboBoxMesa;

	public static void main(String[] args) {
		try {
			VentanaPedido dialog = new VentanaPedido();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setUpController();
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public VentanaPedidoController setUpController() {
		return new VentanaPedidoController(this);
	}

	public VentanaPedido() {
		JLabel lblFecha = new JLabel("Fecha");
		lblFecha.setHorizontalAlignment(SwingConstants.RIGHT);
		lblFecha.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblFecha.setBounds(10, 27, 116, 30);
		getPanelFormulario().add(lblFecha);
		
		JDateChooser dateChooser = new JDateChooser();
		dateChooser.setBounds(132, 30, 136, 20);
		getPanelFormulario().add(dateChooser);
		
		JLabel lblTotal = new JLabel("Total");
		lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);
		lblTotal.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblTotal.setBounds(10, 60, 116, 30);
		getPanelFormulario().add(lblTotal);
		
		textFieldTotal = new JTextField();
		textFieldTotal.setBounds(132, 66, 86, 20);
		getPanelFormulario().add(textFieldTotal);
		textFieldTotal.setColumns(10);
		
		JLabel lblTipo = new JLabel("Tipo");
		lblTipo.setHorizontalAlignment(SwingConstants.RIGHT);
		lblTipo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblTipo.setBounds(10, 91, 116, 30);
		getPanelFormulario().add(lblTipo);
		
		comboBoxTipo = new JComboBox<Object>();
		comboBoxTipo.addItem("LOCAL");
		comboBoxTipo.addItem("DELIVERY");
		comboBoxTipo.addItem("LLEVAR");
		comboBoxTipo.setBounds(132, 97, 136, 20);
		getPanelFormulario().add(comboBoxTipo);
		
		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setHorizontalAlignment(SwingConstants.RIGHT);
		lblCliente.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblCliente.setBounds(10, 124, 116, 30);
		getPanelFormulario().add(lblCliente);
		
		comboBoxCliente = new JComboBox<Object>();
		comboBoxCliente.setBounds(132, 130, 204, 20);
		getPanelFormulario().add(comboBoxCliente);
		
		JLabel lblFuncionario = new JLabel("Funcionario");
		lblFuncionario.setHorizontalAlignment(SwingConstants.RIGHT);
		lblFuncionario.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblFuncionario.setBounds(10, 156, 116, 30);
		getPanelFormulario().add(lblFuncionario);
		
		comboBoxFuncionario = new JComboBox<Object>();
		comboBoxFuncionario.setBounds(132, 162, 204, 20);
		getPanelFormulario().add(comboBoxFuncionario);
		
		JLabel lblMesa = new JLabel("Mesa");
		lblMesa.setHorizontalAlignment(SwingConstants.RIGHT);
		lblMesa.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblMesa.setBounds(10, 189, 116, 30);
		getPanelFormulario().add(lblMesa);
		
		comboBoxMesa = new JComboBox<Object>();
		comboBoxMesa.setBounds(132, 195, 136, 20);
		getPanelFormulario().add(comboBoxMesa);
		
		JLabel lblEstado = new JLabel("Estado");
		lblEstado.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEstado.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblEstado.setBounds(10, 222, 116, 28);
		getPanelFormulario().add(lblEstado);
		
		JCheckBox chckbxActivo = new JCheckBox("Activo");
		chckbxActivo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		chckbxActivo.setBounds(131, 223, 116, 23);
		getPanelFormulario().add(chckbxActivo);
	}

	@Override
	protected String getTitulo() {
		return "Registro de Pedidos";
	}

	@Override
	protected String getTituloFormulario() {
		return "Datos del Pedido";
	}
}
