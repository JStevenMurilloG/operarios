package model;

public class Operario {
	private String nombre;
	private String identificacion;
	private double sueldoActual;
	private int AniosAntiguedad;
	private double sueldoNuevo;
	private double aumento;
	
	public Operario() {
	}
	
	public Operario(String nombre, String identificacion, double sueldoActual, int aniosAntiguedad, double sueldoNuevo,
			double aumento) {
		this.nombre = nombre;
		this.identificacion = identificacion;
		this.sueldoActual = sueldoActual;
		AniosAntiguedad = aniosAntiguedad;
		this.sueldoNuevo = sueldoNuevo;
		this.aumento = aumento;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getIdentificacion() {
		return identificacion;
	}

	public void setIdentificacion(String identificacion) {
		this.identificacion = identificacion;
	}

	public double getSueldoActual() {
		return sueldoActual;
	}

	public void setSueldoActual(double sueldoActual) {
		this.sueldoActual = sueldoActual;
	}

	public int getAniosAntiguedad() {
		return AniosAntiguedad;
	}

	public void setAniosAntiguedad(int aniosAntiguedad) {
		AniosAntiguedad = aniosAntiguedad;
	}

	public double getSueldoNuevo() {
		return sueldoNuevo;
	}

	public void setSueldoNuevo(double sueldoNuevo) {
		this.sueldoNuevo = sueldoNuevo;
	}

	public double getAumento() {
		return aumento;
	}

	public void setAumento(double aumento) {
		this.aumento = aumento;
	}

	
	
}
