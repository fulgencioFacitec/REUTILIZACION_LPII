package py.edu.facitec.gastronomia.controladores;

import py.edu.facitec.gastronomia.vista.VentanaCombo;
import py.edu.facitec.reutilizacion.interfaces.AccionesABM;

public class VentanaComboController implements AccionesABM {
	
	private VentanaCombo vCombo;

	public VentanaComboController(VentanaCombo vCombo) {
		this.vCombo = vCombo;
		this.vCombo.getMiToolbar().setAcciones(this);
	}

	@Override
	public void nuevo() {
		System.out.println("Nuevo Combo");
	}

	@Override
	public void modificar() {
		System.out.println("Modificar Combo");
	}

	@Override
	public void eliminar() {
		System.out.println("Eliminar Combo");
	}

	@Override
	public void guardar() {
		System.out.println("Guardar Combo");
	}

	@Override
	public void cancelar() {
		System.out.println("Cancelar Combo");
	}

	@Override
	public void salir() {
		vCombo.dispose();
	}
}
