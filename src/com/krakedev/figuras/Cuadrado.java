package com.krakedev.figuras;

public class Cuadrado {
	
	public double lado;
	
	public Cuadrado(double lado) {
		this.lado = lado;
	
	}
	
	public double calcularPerimetro() {
		
		double perimetro = 4 * lado;
		return perimetro;
	}
	
	public double calcularArea() {
		
		double area = lado * lado;
		return area;
	}

}
