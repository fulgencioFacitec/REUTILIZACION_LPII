package py.edu.facitec.gastronomia.controladores;

import py.edu.facitec.gastronomia.vista.VentanaFuncionario;
import py.edu.facitec.reutilizacion.interfaces.AccionesABM;

public class VentanaFuncionarioController implements AccionesABM {
	
	private VentanaFuncionario vFuncionario;

	public VentanaFuncionarioController(VentanaFuncionario vFuncionario) {
		this.vFuncionario = vFuncionario;
		this.vFuncionario.getMiToolbar().setAcciones(this);
	}

	@Override
	public void nuevo() {
		System.out.println("Nuevo Funcionario");
	}

	@Override
	public void modificar() {
		System.out.println("Modificar Funcionario");
	}

	@Override
	public void eliminar() {
		System.out.println("Eliminar Funcionario");
	}

	@Override
	public void guardar() {
		System.out.println("Guardar Funcionario");
	}

	@Override
	public void cancelar() {
		System.out.println("Cancelar Funcionario");
	}

	@Override
	public void salir() {
		vFuncionario.dispose();
	}
}
