package py.edu.facitec.proyecto_ventas.controladores;

import py.edu.facitec.proyecto_ventas.vista.VentanaCliente;
import py.edu.facitec.reutilizacion.interfaces.AccionesABM;

public class VentanaClienteController implements AccionesABM{
	
	private VentanaCliente vClientes;

	public VentanaClienteController(VentanaCliente vClientes) {
		this.vClientes = vClientes;
		this.vClientes.getMiToolbar().setAcciones(this);
	}

	@Override
	public void nuevo() {
		System.out.println("Nuevo Cliente");
		
	}

	@Override
	public void modificar() {
		System.out.println("Modificar Cliente");		
	}

	@Override
	public void eliminar() {
		System.out.println("Eliminar Cliente");		
	}

	@Override
	public void guardar() {
		System.out.println("Guardar Cliente");		
	}

	@Override
	public void cancelar() {
		System.out.println("Cancelar Cliente");		
	}

	@Override
	public void salir() {
		vClientes.dispose();
	}
	
	
	
}
