package py.edu.facitec.gastronomia.controladores;

import py.edu.facitec.gastronomia.vista.VentanaPedido;
import py.edu.facitec.reutilizacion.interfaces.AccionesABM;

public class VentanaPedidoController implements AccionesABM {
	
	private VentanaPedido vPedido;

	public VentanaPedidoController(VentanaPedido vPedido) {
		this.vPedido = vPedido;
		this.vPedido.getMiToolbar().setAcciones(this);
	}

	@Override
	public void nuevo() {
		System.out.println("Nuevo Pedido");
	}

	@Override
	public void modificar() {
		System.out.println("Modificar Pedido");
	}

	@Override
	public void eliminar() {
		System.out.println("Eliminar Pedido");
	}

	@Override
	public void guardar() {
		System.out.println("Guardar Pedido");
	}

	@Override
	public void cancelar() {
		System.out.println("Cancelar Pedido");
	}

	@Override
	public void salir() {
		vPedido.dispose();
	}
}
