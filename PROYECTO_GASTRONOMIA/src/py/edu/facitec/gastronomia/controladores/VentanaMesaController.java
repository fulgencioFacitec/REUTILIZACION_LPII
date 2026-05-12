package py.edu.facitec.gastronomia.controladores;

import py.edu.facitec.gastronomia.vista.VentanaMesa;
import py.edu.facitec.reutilizacion.interfaces.AccionesABM;

public class VentanaMesaController implements AccionesABM {
	
	private VentanaMesa vMesa;

	public VentanaMesaController(VentanaMesa vMesa) {
		this.vMesa = vMesa;
		this.vMesa.getMiToolbar().setAcciones(this);
	}

	@Override
	public void nuevo() {
		System.out.println("Nueva Mesa");
	}

	@Override
	public void modificar() {
		System.out.println("Modificar Mesa");
	}

	@Override
	public void eliminar() {
		System.out.println("Eliminar Mesa");
	}

	@Override
	public void guardar() {
		System.out.println("Guardar Mesa");
	}

	@Override
	public void cancelar() {
		System.out.println("Cancelar Mesa");
	}

	@Override
	public void salir() {
		vMesa.dispose();
	}
}
