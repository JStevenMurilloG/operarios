package procesos;

import model.Operario;

public class Procesos {
	
	public void calcularSueldoNuevo(Operario operario) {
		double nuevoSueldo = 0;
		double aumento = 0;
		if(operario.getSueldoActual()<500) {
			if(operario.getAniosAntiguedad()>=10) {
				nuevoSueldo = operario.getSueldoActual() + operario.getSueldoActual() * 0.2;
				aumento = 20;
			}else {
				nuevoSueldo = operario.getSueldoActual() + operario.getSueldoActual() * 0.05;
				aumento=5;
			}
		}else {
			nuevoSueldo = operario.getSueldoActual();
			aumento=0;
		}
		operario.setSueldoNuevo(nuevoSueldo);
		operario.setAumento(aumento);
	
	} 
	
	public void validar() {
		
	}

}
