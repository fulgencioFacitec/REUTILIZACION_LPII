package py.edu.facitec.gastronomia.controladores;

import py.edu.facitec.gastronomia.vista.VentanaProducto;
import py.edu.facitec.reutilizacion.interfaces.AccionesABM;

public class VentanaProductoController implements AccionesABM {
	
	private VentanaProducto vProducto;

	public VentanaProductoController(VentanaProducto vProducto) {
		this.vProducto = vProducto;
		this.vProducto.getMiToolbar().setAcciones(this);
	}

	@Override
	public void nuevo() {
		System.out.println("Nuevo Producto");
	}

	@Override
	public void modificar() {
		System.out.println("Modificar Producto");
	}

	@Override
	public void eliminar() {
		System.out.println("Eliminar Producto");
	}

	@Override
	public void guardar() {
		System.out.println("Guardar Producto");
	}

	@Override
	public void cancelar() {
		System.out.println("Cancelar Producto");
	}

	@Override
	public void salir() {
		vProducto.dispose();
	}
}
