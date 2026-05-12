package py.edu.facitec.gastronomia.controladores;

import py.edu.facitec.gastronomia.vista.VentanaCategoria;
import py.edu.facitec.reutilizacion.interfaces.AccionesABM;

public class VentanaCategoriaController implements AccionesABM {
	
	private VentanaCategoria vCategoria;

	public VentanaCategoriaController(VentanaCategoria vCategoria) {
		this.vCategoria = vCategoria;
		this.vCategoria.getMiToolbar().setAcciones(this);
	}

	@Override
	public void nuevo() {
		System.out.println("Nueva Categoria");
	}

	@Override
	public void modificar() {
		System.out.println("Modificar Categoria");
	}

	@Override
	public void eliminar() {
		System.out.println("Eliminar Categoria");
	}

	@Override
	public void guardar() {
		System.out.println("Guardar Categoria");
	}

	@Override
	public void cancelar() {
		System.out.println("Cancelar Categoria");
	}

	@Override
	public void salir() {
		vCategoria.dispose();
	}
}
