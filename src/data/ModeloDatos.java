package data;

import java.util.HashMap;

import model.Operario;

public class ModeloDatos {

 HashMap<String, Operario> operarios;
	
	public ModeloDatos() {
		operarios = new HashMap <>();
	}
	

	public String registrarOperario(Operario operario) {
		    if (operarios.containsKey(operario.getIdentificacion())) {
		        return "El operario ya esta creado";
		    } else {
		        operarios.put(operario.getIdentificacion(), operario);
		        return "ok";
		    }
		}
		 
	
	public Operario consultarOperario(String identificacion) {
		  if(operarios.containsKey(identificacion)){
				 return operarios.get(identificacion);
				
			  }else {
				  return null;
			  }
	}
	
	 public String imprimirListaOperario() {
		  String msj="DATOS OPERARIOS\n";
		  for (Operario operario : operarios.values()) {
		  msj+="Nombre: "+operario.getNombre()+", Identificacion: "+operario.getIdentificacion()

		  +"\n";

		  msj+=" Sueldo Actual "+operario.getSueldoActual()+", Antiguedad: "+operario.getAniosAntiguedad()+", ";
		  msj+=" Sueldo Nuevo: "+operario.getSueldoNuevo()+", Aumento:"+ operario.getAumento() 
		  +"\n";
		  }
		  return msj;
	  }
	  
	 
	 public String actualizarOperario(String identificacion, Operario operario) {
		 double aumento = 0;
		 if(operarios.containsKey(identificacion)) { 
			 operarios.replace(identificacion, operario);
			 return "ok";
		 }else {
			 return "No se pudo actualizar";
		 }
	 }
	 
	 public boolean eliminarOperario(String Identificacion) {
		 if(operarios.containsKey(Identificacion)) {
			 operarios.remove(Identificacion);
			 return true;
		 }else {
			 return false;
		 }
		 
	 }
}
