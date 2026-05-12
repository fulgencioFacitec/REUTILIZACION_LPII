package py.edu.facitec.gastronomia.controladores;

import py.edu.facitec.gastronomia.vista.VentanaClientes;
import py.edu.facitec.reutilizacion.interfaces.AccionesABM;

public class VentanaClienteController implements AccionesABM{
	
	private VentanaClientes vClientes;

	public VentanaClienteController(VentanaClientes vClientes) {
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
